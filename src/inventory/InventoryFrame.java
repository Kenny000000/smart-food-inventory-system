package inventory;

// Importing the main dashboard frame
import main.MainDashboard;
import model.FoodData;
// Importing Swing components
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

//date imports
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// Importing AWT components for layouts and styling
import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import model.InventoryItem;

public class InventoryFrame extends JFrame {

    // Text fields for entering food information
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
        lblTitle.setFont(new Font("Segoe UI",Font.BOLD,22));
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
        
        formPanel.add(new JLabel("Expiry Date (yyyy/MM/dd)"));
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
            
            //Expiry date if empty
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            try {
                LocalDate.parse(expiryDate, formatter);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,"Please enter date as yyyy/MM/dd");
                return;
            }
        
        
        //Create new object
        int qty;
        try {
            qty = Integer.parseInt(txtQuantity.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Please enter a valid quantity.");
            return;
        }
        
        if (qty < 0) {
            JOptionPane.showMessageDialog(this,"Quantity cannot be negative.");
            return;
        }
        
        InventoryItem item = new InventoryItem(
            itemId++,
            foodName,
            category,
            qty,
            expiryDate,
            getStatus(qty)
        );

        tableModel.addRow(new Object[]{
            item.getId(),
            item.getFoodName(),
            item.getCategory(),
            item.getQuantity(),
            item.getExpiryDate(),
            item.getStatus()
        });

        FoodData.inventoryItems.add(item);
        saveItemToFile(item);
        
        // Clear form fields
        clearFields();
        });
        
        // Update item button
        btnUpdate.addActionListener(e -> {
            int row = inventoryTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,"Select a row first.");
                return;
            }
            int qty;
            try {
                qty = Integer.parseInt(txtQuantity.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Please enter a valid quantity.");
                return;
            }
            if (qty < 0) {
                JOptionPane.showMessageDialog(this,"Quantity cannot be negative.");
                return;
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            try {
                LocalDate.parse(txtExpiryDate.getText(), formatter);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,"Please enter date as yyyy/MM/dd");
                return;
            }

            // Update object in FoodData
            InventoryItem item = FoodData.inventoryItems.get(row);

            item.setFoodName(txtFoodName.getText());
            item.setCategory(cmbCategory.getSelectedItem().toString());
            item.setQuantity(qty);
            item.setExpiryDate(txtExpiryDate.getText());
            item.setStatus(getStatus(qty));

            // Update table
            tableModel.setValueAt(item.getFoodName(), row, 1);
            tableModel.setValueAt(item.getCategory(), row, 2);
            tableModel.setValueAt(item.getQuantity(), row, 3);
            tableModel.setValueAt(item.getExpiryDate(), row, 4);
            tableModel.setValueAt(item.getStatus(), row, 5);

            JOptionPane.showMessageDialog(this,"Item Updated Successfully!");
            clearFields();
        });

        // Delete item button
        btnDelete.addActionListener(e -> {

            int row = inventoryTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,"Select a row first.");
                return;
            }
            
            FoodData.inventoryItems.remove(row);
           
            // Renumber IDs
            resetItemIds();
            
            // Refresh table
            tableModel.setRowCount(0);
            
            for (InventoryItem item : FoodData.inventoryItems) {
                tableModel.addRow(new Object[]{
                    item.getId(),
                    item.getFoodName(),
                    item.getCategory(),
                    item.getQuantity(),
                    item.getExpiryDate(),
                    item.getStatus()
                });
            }
            
            saveAllItemsToFile();
            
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
    
    //Checks status
    private String getStatus(int quantity) {
        if (quantity <= 0) {
            return "Not Available";
        } else if (quantity <= 5) {
            return "Low Stock";
        } else {
            return "Available";
        }
    }
    
    //used when adding new item
    private void saveItemToFile(InventoryItem item) {    
        try (BufferedWriter writer =
           new BufferedWriter(new FileWriter("inventory.txt", true))) {
           writer.write(
                item.getId() + "," +
                item.getFoodName() + "," +
                item.getCategory() + "," +
                item.getQuantity() + "," +
                item.getExpiryDate() + "," +
                item.getStatus()
                );
            writer.newLine();
            System.out.println("Saved: " + item.getFoodName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //this is used after updating and deleting inventory items
    private void saveAllItemsToFile() {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("inventory.txt"))) {
            for (InventoryItem item : FoodData.inventoryItems) {
                writer.write(
                    item.getId() + "," +
                    item.getFoodName() + "," +
                    item.getCategory() + "," +
                    item.getQuantity() + "," +
                    item.getExpiryDate() + "," +
                    item.getStatus()
                );
                writer.newLine();
            }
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

                InventoryItem item = new InventoryItem(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    Integer.parseInt(data[3]),
                    data[4],
                    getStatus(Integer.parseInt(data[3]))
                );

                FoodData.inventoryItems.add(item);

                tableModel.addRow(new Object[]{
                        item.getId(),
                        item.getFoodName(),
                        item.getCategory(),
                        item.getQuantity(),
                        item.getExpiryDate(),
                        item.getStatus()
                });

                if (item.getId() >= itemId) {
                    itemId = item.getId() + 1;
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet
        }
    }
    
    /**
    * Reassigns IDs so they remain sequential after
    * items are deleted.
    */
    private void resetItemIds() {
        int newId = 1;
        for (InventoryItem item : FoodData.inventoryItems) {
            item.setId(newId);
            newId++;
        }
        itemId = newId;
    }
}