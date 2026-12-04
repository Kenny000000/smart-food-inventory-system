package inventory;

// Importing the main dashboard frame
import main.MainDashboard;
import model.FoodData;
// Importing Swing components
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

// Importing AWT components for layouts and styling
import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class InventoryFrame extends JFrame {

    // Text fields used to enter food information
    private JTextField txtFoodName;
    private JTextField txtQuantity;
    private JTextField txtExpiryDate;

    // Drop-down box used to select a food category
    private JComboBox<String> cmbCategory;

    // Inventory table and its model
    private JTable inventoryTable;
    private DefaultTableModel tableModel;

    // Counter used to generate item IDs
    private int itemId = 1;

    // Constructor for InventoryFrame
    public InventoryFrame() {

        // Configure frame settings
        setTitle("Smart Food Inventory System - Inventory Management");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header section
        JPanel headerPanel = new JPanel();

        // Set header background colour
        headerPanel.setBackground(new Color(46, 125, 50));

        JLabel lblTitle = new JLabel("Food Inventory Management");

        // Styling title label
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                22
        ));
        headerPanel.add(lblTitle);
        add(headerPanel, BorderLayout.NORTH);
        // Form Panel
        JPanel formPanel = new JPanel();
        // Create a grid layout for labels,
        // text fields and buttons
        formPanel.setLayout(new GridLayout(11,1,5,5));
        formPanel.setBorder(new EmptyBorder(20,20,20,20));

        // Create text fields
        txtFoodName = new JTextField();
        txtQuantity = new JTextField();
        txtExpiryDate = new JTextField();

        // Create category combo box
        cmbCategory = new JComboBox<>(new String[]{
                "Fruit",
                "Vegetables",
                "Dairy",
                "Meat",
                "Drinks"
        });

        // Add labels and fields to form
        formPanel.add(new JLabel("Food Name"));
        formPanel.add(txtFoodName);
        
        formPanel.add(new JLabel("Category"));
        formPanel.add(cmbCategory);
        
        formPanel.add(new JLabel("Quantity"));
        formPanel.add(txtQuantity);
        
        formPanel.add(new JLabel("Expiry Date"));
        formPanel.add(txtExpiryDate);

        // Create buttons
        JButton btnAdd = new JButton("Add Item");
        JButton btnUpdate = new JButton("Update Item");
        JButton btnDelete = new JButton("Delete Item");
        JButton btnBack = new JButton("Back");

        // Add buttons to panel
        formPanel.add(btnAdd);
        formPanel.add(btnUpdate);
        formPanel.add(btnDelete);
        formPanel.add(btnBack);

        add(formPanel, BorderLayout.WEST);
        // Inventory Table

        // Define column names
        String[] columns = {
                "ID",
                "Food Name",
                "Category",
                "Quantity",
                "Expiry Date",
                "Status"
        };

        // Create table model
        tableModel = new DefaultTableModel(columns, 0);

        // Create table using the model
        inventoryTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer,int row,int column) {

                Component c = super.prepareRenderer(renderer, row, column);

                String status = getValueAt(row, 5).toString();

                if (status.equals("Available")) {
                    c.setBackground(new Color(200, 255, 200)); // Green
                }
                else if (status.equals("Low Stock")) {
                    c.setBackground(new Color(255, 255, 150)); // Yellow
                }
                else if (status.equals("Not Available")) {
                    c.setBackground(new Color(255, 180, 180)); // Red
                }
                else {
                    c.setBackground(Color.WHITE);
                }

                return c;
            }
        };
        inventoryTable.setAutoCreateRowSorter(true);

        // Load saved inventory items
        loadInventoryFromFile();

        // Set row height
        inventoryTable.setRowHeight(25);

        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(inventoryTable);
        add(scrollPane, BorderLayout.CENTER);
        
        // Footer Section
        JPanel footerPanel = new JPanel();
        JLabel lblFooter = new JLabel("Inventory Module - GUI Prototype");
        footerPanel.add(lblFooter);
        add(footerPanel, BorderLayout.SOUTH);
        
        // Add item button
        btnAdd.addActionListener(e -> {
            
            // Retrieve values from input fields
            String foodName = txtFoodName.getText();
            String category = cmbCategory.getSelectedItem().toString();
            String quantity = txtQuantity.getText();
            String expiryDate = txtExpiryDate.getText();

            // Check if any fields are empty
            if (foodName.isEmpty()|| quantity.isEmpty()|| expiryDate.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Please fill all fields.");
                return;
            }
        
        
        //Create new object
        int qty;
        try {
            qty = Integer.parseInt(quantity);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Please enter a valid quantity.");
            return;
        }
        if (qty < 0) {
            JOptionPane.showMessageDialog(this,
                    "Quantity cannot be negative.");
            return;
        }
        Object[] newItem = {
            itemId++,
            foodName,
            category,
            qty,
            expiryDate,
            getStatus(qty)
        };
        // Add to table
        tableModel.addRow(newItem);

        // Add to shared list
        FoodData.inventoryItems.add(newItem);
        

        // Save to inventory.txt
        saveItemToFile(newItem);
        
        // Clear form fields
        clearFields();
        });
        // Update item button
        btnUpdate.addActionListener(e -> {
            // Get selected table row
            int row = inventoryTable.getSelectedRow();
            // Ensure a row is selected
            if (row == -1) {
                JOptionPane.showMessageDialog(this,"Select a row first.");
                return;
            }

            // Update selected row data
            int qty = Integer.parseInt(txtQuantity.getText());
            
            tableModel.setValueAt(txtFoodName.getText(), row, 1);
            tableModel.setValueAt(cmbCategory.getSelectedItem(), row, 2);
            tableModel.setValueAt(qty, row, 3);
            tableModel.setValueAt(txtExpiryDate.getText(), row, 4);
            tableModel.setValueAt(getStatus(qty), row, 5);

            JOptionPane.showMessageDialog(this,"Item Updated Successfully!");
            clearFields();
        });

        // Delete item button
        btnDelete.addActionListener(e -> {
            // Get selected row
            int row = inventoryTable.getSelectedRow();
            // Ensure a row is selected first
            if (row == -1) {
                JOptionPane.showMessageDialog(this,"Select a row first.");
                return;
            }
            // Remove selected row
            tableModel.removeRow(row);
            JOptionPane.showMessageDialog(this,"Item Deleted Successfully!");
            clearFields();
        });
        
        // Table row selection
        inventoryTable.getSelectionModel().addListSelectionListener(e -> {int row = inventoryTable.getSelectedRow();
                    // Load selected row data
                    // into text fields
                    if (row != -1) {
                        txtFoodName.setText(tableModel.getValueAt(row,1).toString());
                        cmbCategory.setSelectedItem(tableModel.getValueAt(row,2));
                        txtQuantity.setText(tableModel.getValueAt(row,3).toString());
                        txtExpiryDate.setText(tableModel.getValueAt(row,4).toString());
                    }
                });
        
        //Back button
        btnBack.addActionListener(e -> {
            // Close current frame
            dispose();
            // Open dashboard
            new MainDashboard().setVisible(true);
        });
    }

    // Method used to clear all input fields
    private void clearFields() {
        txtFoodName.setText("");
        txtQuantity.setText("");
        txtExpiryDate.setText("");
        cmbCategory.setSelectedIndex(0);
        inventoryTable.clearSelection();
    }
    private String getStatus(int quantity) {
        if (quantity <= 0) {
            return "Not Available";
        } else if (quantity <= 5) {
            return "Low Stock";
        } else {
            return "Available";
        }
    }
    private void saveItemToFile(Object[] item) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("inventory.txt", true))) {

            writer.write(
                    item[0] + "," +
                    item[1] + "," +
                    item[2] + "," +
                    item[3] + "," +
                    item[4] + "," +
                    item[5]
            );

            writer.newLine();
            System.out.println("Saved: " + item[1]);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadInventoryFromFile() {
        try (BufferedReader reader =
                new BufferedReader(new FileReader("inventory.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int qty = Integer.parseInt(data[3]);
                data[5] = getStatus(qty);

                tableModel.addRow(data);
                FoodData.inventoryItems.add(data);

                int currentId = Integer.parseInt(data[0]);

                if (currentId >= itemId) {
                    itemId = currentId + 1;
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet
        }
    }
}