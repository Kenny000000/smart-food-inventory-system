/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package reminders;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.awt.GridLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;


/**
 * Allows users to view, search, update, dismiss
 * and delete existing food expiry reminders.
 * Displays reminder information 
 * @author emoshiogweomokhudu
 */
public class ViewandSearchReminder extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewandSearchReminder.class.getName());
    
    // Accesses the shared reminder manager
    private final ReminderManager manager = ReminderDashboard.getManager();
    
    // Accesses the user's saved reminder preferences
    private final ReminderPreferences preferences = ReminderDashboard.getPreferences();
    
    // Stores and manages the information displayed in the JTable
    private DefaultTableModel tableModel;
    
    // Determines whether the user's default reminder view is applied
    private boolean useDefaultView = true;
    

    /**
     * Creates new form ViewandSearchReminder
     */
    public ViewandSearchReminder() {
        initComponents();
        
        // Configures the reminder table
        setupTable();
        
        // Loads previously saved reminders and preferences

        boolean loaded = ReminderDashboard.loadReminderData(this);
        
        // Disables reminder operations if saved data cannot be loaded
        btnSearchReminder.setEnabled(loaded);
        btnDisplayAll.setEnabled(loaded);
        btnUpdateReminder.setEnabled(loaded);
        btnDismissedReminder.setEnabled(loaded);
        btnDeleteReminder.setEnabled(loaded);
        
        // Displays reminders if the data was loaded successfully
        if (loaded){
            refreshTable();
        }
        
    }
    
    // Configures the JTable used to display reminder information
    private void setupTable(){
        
        // Defines the column headings for the reminder table

        String[] columns = {
            "Reminder ID",
            "Food",
            "Expiry",
            "Type",
            "Status"
        };
        
        // Creates an empty table model with the defined columns

        tableModel = new DefaultTableModel(columns, 0){
            
            // Prevents users from editing reminder details directly in the table
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        // Assigns the table model to the JTable
        tblReminders.setModel(tableModel);
        
        // Allows only one reminder to be selected at a time
        tblReminders.setSelectionMode(
        ListSelectionModel.SINGLE_SELECTION);
        
        // Prevents users from rearranging the table columns

        tblReminders.getTableHeader()
                .setReorderingAllowed(false);
    }
    
    private void displayReminders(ArrayList<Reminder> reminders){
        
        // Clears existing rows before displaying updated information
        tableModel.setRowCount(0);
        
        // Sorts urgent reminders first if prioritisation is enabled
        if (preferences.isPrioritiseUrgent()){
            
            // Uses polymorphism to retrieve the priority of each reminder type
            reminders.sort((first, second) ->
            Integer.compare(
            second.getPriority(),
            first.getPriority()));
        }
         // Loops through each reminder object in the ArrayList
        for (Reminder reminder : reminders){
            
            // Retrieves reminder details using getter methods
            Object[] row = {
                reminder.getReminderId(),
                reminder.getFoodName(),
                reminder.getExpiryDate(),
                reminder.getReminderType(),
                reminder.getStatus()
            };
            
            // Adds the reminder information as a new table row
            tableModel.addRow(row);
        }
    }
    
    private void refreshTable(){
        
        ArrayList<Reminder> reminders;
        
        // Adds the reminder information as a new table row
        if(useDefaultView){
            
            // Retrieves the user's saved view preference
            String defaultView = preferences.getDefaultReminderView();
            
            // Displays reminders with an Active status
            if ("Active Reminders".equals(defaultView)){
                
                reminders = manager.filterByStatus("Active");
            
            // Displays only urgent reminder objects
            }else if ("Urgent Reminders".equals(defaultView)){
                
            // Removes standard reminders from the display list
            // without deleting them from the manager
                reminders = manager.getAllReminder();
                
                reminders.removeIf(reminder ->
                !"Urgent Reminder".equals(
                reminder.getReminderType()));
                
            }else{
                // Retrieves all stored reminders
                reminders = manager.getAllReminder();
                
            }
        }else{
            // Retrieves reminders matching the user's search input
            reminders = manager.searchReminders(
            TFSearchReminder.getText().trim());
        }
        
        // Displays the selected or filtered reminders in the table
        displayReminders(reminders);
    }
    
    private Reminder getSelectedReminder() {
        
        // Retrieves the index of the selected table row
        int selectedRow = tblReminders.getSelectedRow();
        
        // Validates that a reminder has been selected
        if (selectedRow == -1){
            
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a reminder first.",
                    "No Reminder Selected",
                    JOptionPane.WARNING_MESSAGE);
            
            return null;
        }
        
        // Converts the selected row to its corresponding table model index
        int modelRow = tblReminders.convertRowIndexToModel(selectedRow);
        
        // Retrieves the unique reminder ID from the selected row
        String reminderId = tableModel
                .getValueAt(modelRow, 0).toString();
                
                // Finds and returns the matching reminder object
                return manager.getReminderById(reminderId);
    }
    private boolean saveChanges(){
        
        try{
            
            // Saves the updated reminders to permanent storage
            ReminderDashboard.saveReminderData();
            
            return true;
        } catch (IOException ex){
            
            // Handles errors that occur when writing to the file
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save changes.\n"
                    + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
            
            // Indicates that the changes could not be saved
            return false;
        }
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblViewRemindersTitle = new javax.swing.JLabel();
        btnUpdateReminder = new javax.swing.JButton();
        btnDismissedReminder = new javax.swing.JButton();
        btnDeleteReminder = new javax.swing.JButton();
        btnBackDashboard = new javax.swing.JButton();
        TFSearchReminder = new javax.swing.JTextField();
        btnSearchReminder = new javax.swing.JButton();
        scrReminders = new javax.swing.JScrollPane();
        tblReminders = new javax.swing.JTable();
        btnDisplayAll = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblViewRemindersTitle.setBackground(new java.awt.Color(46, 125, 50));
        lblViewRemindersTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblViewRemindersTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblViewRemindersTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblViewRemindersTitle.setText("SDG 12: View & Search Reminders");
        lblViewRemindersTitle.setToolTipText("");
        lblViewRemindersTitle.setOpaque(true);

        btnUpdateReminder.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUpdateReminder.setText("Update");
        btnUpdateReminder.addActionListener(this::btnUpdateReminderActionPerformed);

        btnDismissedReminder.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDismissedReminder.setText("Dismiss");
        btnDismissedReminder.addActionListener(this::btnDismissedReminderActionPerformed);

        btnDeleteReminder.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDeleteReminder.setText("Delete");
        btnDeleteReminder.addActionListener(this::btnDeleteReminderActionPerformed);

        btnBackDashboard.setBackground(new java.awt.Color(198, 40, 40));
        btnBackDashboard.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBackDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnBackDashboard.setText("Back to Reminder Dashboard");
        btnBackDashboard.addActionListener(this::btnBackDashboardActionPerformed);

        btnSearchReminder.setText("🔍");
        btnSearchReminder.addActionListener(this::btnSearchReminderActionPerformed);

        tblReminders.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Food", "Expiry", "Status"
            }
        ));
        tblReminders.getTableHeader().setReorderingAllowed(false);
        scrReminders.setViewportView(tblReminders);

        btnDisplayAll.setBackground(new java.awt.Color(56, 142, 60));
        btnDisplayAll.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDisplayAll.setForeground(new java.awt.Color(255, 255, 255));
        btnDisplayAll.setText("Display All");
        btnDisplayAll.addActionListener(this::btnDisplayAllActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblViewRemindersTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TFSearchReminder, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                        .addComponent(btnSearchReminder, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(scrReminders)
                    .addComponent(btnDisplayAll, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUpdateReminder, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                            .addComponent(btnDeleteReminder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnBackDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDismissedReminder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(85, 85, 85))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(lblViewRemindersTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSearchReminder, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TFSearchReminder, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(scrReminders, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDisplayAll, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUpdateReminder, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDismissedReminder, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnDeleteReminder, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBackDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateReminderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateReminderActionPerformed
        
        // Retrieves the selected reminder object
        Reminder existing = getSelectedReminder();
        
        // Stops the operation if no reminder has been selected
        if (existing == null){
            return;
        }
        
        // Creates input fields containing the existing reminder details
        JTextField foodNameField = new JTextField(existing.getFoodName());
        
        JTextField foodIdField = new JTextField(existing.getFoodItemId());
         
        JTextField expiryField = new JTextField(existing.getExpiryDate().toString());
          
        JTextField daysField = new JTextField(String.valueOf(existing.getDaysBeforeExpiry()));
        
        // Creates a combo box containing the available reminder types
        JComboBox<String> typeBox = new JComboBox<>(new String[]{
            "Expiry Reminder",
            "Urgent Reminder"
        });
        
        // Selects the existing reminder type by default
        typeBox.setSelectedItem(
        existing.getReminderType());
        
        // Creates a panel to organise the update form components
        JPanel panel = new JPanel(
        new GridLayout(0, 2, 8, 8));
        
        // Adds labels and input fields to the update form
        panel.add(new JLabel("Food Item ID:"));
        panel.add(foodIdField);
        
        panel.add(new JLabel("Food Name:"));
        panel.add(foodNameField);
        
        panel.add(new JLabel("Expiry Date(YYYY-MM-DD):"));
        panel.add(expiryField);
        
        panel.add(new JLabel("ReminderType:"));
        panel.add(typeBox);
        
        panel.add(new JLabel("Days Before Expiry:"));
        panel.add(daysField);
        
        // Displays the update form and requests user confirmation
        int answer = JOptionPane.showConfirmDialog(
        this,
        panel,
        "Update Reminder",
        JOptionPane.OK_CANCEL_OPTION,
        JOptionPane.PLAIN_MESSAGE);
        
        // Cancels the update if the user does not select OK
        if (answer != JOptionPane.OK_OPTION){
            return;
        }
        
        try{
            
            // Retrieves the updated information entered by the user
            String foodId = foodIdField.getText().trim();
            
            String foodName = foodNameField.getText().trim();
            
            // Converts the entered expiry date into a LocalDate object
            LocalDate expiryDate = LocalDate.parse(expiryField.getText().trim());
            
            // Converts the entered reminder days into an integer
            int days = Integer.parseInt(daysField.getText().trim());
            
            // Retrieves the selected reminder type
            String type = (String) typeBox.getSelectedItem();
            
            // Validates that the required text fields are not empty
            if (foodId.isEmpty() || foodName.isEmpty()){
                
                JOptionPane.showMessageDialog(
                this,
                "Food ID and food name are required.");
                
                return;
            }
            
            // Validates that reminder days are within the allowed range
            if (days < 0 || days > 365){
                
                JOptionPane.showMessageDialog(
                this,
                "Reminder days must be betweeen 0 and 365.");
                
                return;
            }
            
            // Uses the parent Reminder type to hold different subclass objects
          // Demonstrates polymorphism
            Reminder updatedReminder;
            
       // Creates an updated urgent reminder if urgent is selected
        // Preserves the original reminder ID and creation date
            if ("Urgent Reminder".equals(type)){
                
                updatedReminder = new UrgentReminder(
                existing.getReminderId(),
                foodId,
                foodName,
                expiryDate,
                existing.getCreatedDate(),
                days);
            
            }else{
                
                // Creates an updated standard expiry reminder
                updatedReminder = new ExpiryReminder(
                existing.getReminderId(),
                foodId,
                foodName,
                expiryDate,
                existing.getCreatedDate(),
                days);
            }
            // Replaces the existing reminder with the updated object
            if (manager.updateReminder(
            existing.getReminderId(),
            updatedReminder)){
                
                // Saves the updated reminder to permanent storage
                if (saveChanges()){
                    
                    // Refreshes the table to display the updated information
                    refreshTable();
                    
                    // Confirms that the reminder was updated successfully
                    JOptionPane.showMessageDialog(
                    this,
                    "Reminder updated successfully.");
                    
                }else{
                    
                    // Restores the original reminder if file writing fails
                    manager.updateReminder(
                    existing.getReminderId(),
                    existing);
                    
                    // Refreshes the table with the restored information
                    refreshTable();
                    
                }
            }
               
            
        } catch (DateTimeParseException ex) {
            // Handles invalid expiry dates and incorrect date formats
            JOptionPane.showMessageDialog(
            this,
            "Invalid date. Please use YYYY-MM-DD.",
            "invalid Date",
            JOptionPane.ERROR_MESSAGE);
            
            
        }catch (NumberFormatException ex){
            // Handles invalid numerical input for reminder days
            JOptionPane.showMessageDialog(
            this,
            "Please enter a valid number of days.",
            "Invalid Input",
            JOptionPane.ERROR_MESSAGE);
            
           
        } catch (IllegalArgumentException ex){
            
             // Handles invalid information when updating a reminder
            JOptionPane.showMessageDialog(
            this,
            ex.getMessage(),
            "Invalid Input",
            JOptionPane.ERROR_MESSAGE);
        }
  
       
    }//GEN-LAST:event_btnUpdateReminderActionPerformed

    private void btnBackDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackDashboardActionPerformed
        // TODO add your handling code here:
        ReminderDashboard dashboard = new ReminderDashboard();
        dashboard.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackDashboardActionPerformed

    private void btnDismissedReminderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDismissedReminderActionPerformed
        
        // Retrieves the reminder selected by the user
        Reminder reminder = getSelectedReminder();
        
        // Stops the operation if no reminder has been selected
        if (reminder == null){
            return;
        }
        
        // Prevents a reminder from being dismissed more than once
        if (reminder.isDismissed()){
            
            JOptionPane.showMessageDialog(
            this,
            "This reminder has already been dismissed.");
            
            return;
            
        }
        // Requests confirmation before dismissing the reminder
        int answer = JOptionPane.showConfirmDialog(
        this,
        "Dismiss the expiry alert for"
        + reminder.getFoodName() + "?",
        "Confirm Dismiss",
        JOptionPane.YES_NO_OPTION);
        
        // Cancels the operation if the user does not confirm
        if(answer != JOptionPane.YES_OPTION){
            return;
        }
        
        // Updates the dismissal status of the selected reminder
        if (manager.dismissReminder(
        reminder.getReminderId())){
            
            // Saves the updated dismissal status to the file
            if(saveChanges()){
                
                // Refreshes the table to display the new reminder status
                refreshTable();
                
                // Confirms that the reminder was dismissed successfully
                JOptionPane.showMessageDialog(
                this,
                "Reminder dismissed successfully.");
                
            }else{
                // Restores the original dismissal status if saving fails
                reminder.setDismissed(false);
                
                refreshTable();
                
            }
        }
    
    }//GEN-LAST:event_btnDismissedReminderActionPerformed

    private void btnDeleteReminderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteReminderActionPerformed
       
        // Retrieves the selected reminder object 
        Reminder reminder = getSelectedReminder();
        
        // Stops the operation if no reminder has been selected
        if(reminder == null){
            return;
        }
        
         // Requests user confirmation before deleting the reminder
        int answer = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to delete the reminder for "
        + reminder.getFoodName() + "?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);
        
        // Cancels deletion if the user does not confirm
        if (answer != JOptionPane.YES_OPTION){
            return;
        }
        // Removes the selected reminder using its unique ID
        if (manager.deleteReminder(
        reminder.getReminderId())){
            
             // Saves the updated reminder records to permanent storage
            if(saveChanges()){
                
                // Refreshes the table after successful deletion
                refreshTable();
                
                // Confirms that the reminder was deleted successfully
                JOptionPane.showMessageDialog(
                this,
                "Reminder deleted successfully.");
                
                
            }else{
                
                // Restores the deleted reminder if file writing fails
                manager.addReminder(reminder);
                
                // Refreshes the table with the restored reminder
                refreshTable();
            }
        }
    }//GEN-LAST:event_btnDeleteReminderActionPerformed

    private void btnDisplayAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDisplayAllActionPerformed
       // Clears the user's previous search input
        TFSearchReminder.setText("");
        
        // Disables the default view filter
        useDefaultView = false;
        
        // Retrieves and displays all reminders from the ArrayList
        displayReminders(manager.getAllReminder());
    }//GEN-LAST:event_btnDisplayAllActionPerformed

    private void btnSearchReminderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchReminderActionPerformed
            // Disables the default view to allow keyword searching
        useDefaultView = false;
        
        // Refreshes the table with matching search results
        refreshTable();
        
        // Checks whether any matching reminders were found
        if (tableModel.getRowCount() == 0){
            
            // Informs the user if the search returned no results
            JOptionPane.showMessageDialog(
            this,
            "No matching reminders found.",
            "Search Results",
            JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnSearchReminderActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Metal".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ViewandSearchReminder().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TFSearchReminder;
    private javax.swing.JButton btnBackDashboard;
    private javax.swing.JButton btnDeleteReminder;
    private javax.swing.JButton btnDismissedReminder;
    private javax.swing.JButton btnDisplayAll;
    private javax.swing.JButton btnSearchReminder;
    private javax.swing.JButton btnUpdateReminder;
    private javax.swing.JLabel lblViewRemindersTitle;
    private javax.swing.JScrollPane scrReminders;
    private javax.swing.JTable tblReminders;
    // End of variables declaration//GEN-END:variables
}
