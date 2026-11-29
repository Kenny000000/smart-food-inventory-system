/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package smart.food.inventory;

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
 *
 * @author emoshiogweomokhudu
 */
public class ViewandSearchReminder extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewandSearchReminder.class.getName());
    
    private final ReminderManager manager = ReminderDashboard.getManager();
    
    private final ReminderPreferences preferences = ReminderDashboard.getPreferences();
    
    private DefaultTableModel tableModel;
    
    private boolean useDefaultView = true;
    

    /**
     * Creates new form ViewandSearchReminder
     */
    public ViewandSearchReminder() {
        initComponents();
        
        setupTable();
        
        boolean loaded = ReminderDashboard.loadReminderData(this);
        
        btnSearchReminder.setEnabled(loaded);
        btnDisplayAll.setEnabled(loaded);
        btnUpdateReminder.setEnabled(loaded);
        btnDismissedReminder.setEnabled(loaded);
        btnDeleteReminder.setEnabled(loaded);
        
        if (loaded){
            refreshTable();
        }
        
    }
    
    private void setupTable(){
        
        String[] columns = {
            "Reminder ID",
            "Food",
            "Expiry",
            "Type",
            "Status"
        };
        
        tableModel = new DefaultTableModel(columns, 0){
            
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        tblReminders.setModel(tableModel);
        
        tblReminders.setSelectionMode(
        ListSelectionModel.SINGLE_SELECTION);
        
        tblReminders.getTableHeader()
                .setReorderingAllowed(false);
    }
    
    private void displayReminders(ArrayList<Reminder> reminders){
        
        tableModel.setRowCount(0);
        
        if (preferences.isPrioritiseUrgent()){
            
            reminders.sort((first, second) ->
            Integer.compare(
            second.getPriority(),
            first.getPriority()));
        }
        
        for (Reminder reminder : reminders){
            
            Object[] row = {
                reminder.getReminderId(),
                reminder.getFoodName(),
                reminder.getExpiryDate(),
                reminder.getReminderType(),
                reminder.getStatus()
            };
            
            tableModel.addRow(row);
        }
    }
    
    private void refreshTable(){
        
        ArrayList<Reminder> reminders;
        
        if(useDefaultView){
            
            String defaultView = preferences.getDefaultReminderView();
            
            if ("Active Reminders".equals(defaultView)){
                
                reminders = manager.filterByStatus("Active");
                
            }else if ("Urgent Reminders".equals(defaultView)){
                
                reminders = manager.getAllReminder();
                
                reminders.removeIf(reminder ->
                !"Urgent Reminder".equals(
                reminder.getReminderType()));
                
            }else{
                reminders = manager.getAllReminder();
                
            }
        }else{
            
            reminders = manager.searchReminders(
            TFSearchReminder.getText().trim());
        }
        
        displayReminders(reminders);
    }
    
    private Reminder getSelectedReminder() {
        
        int selectedRow = tblReminders.getSelectedRow();
        
        if (selectedRow == -1){
            
            JOptionPane.showMessageDialog(
            this,
            "Please select a reminder first.",
            "No Reminder Selected",
            JOptionPane.WARNING_MESSAGE);
            
            return null;
        }
        
        int modelRow = tblReminders.convertRowIndexToModel(selectedRow);
        
        String reminderId = tableModel
                .getValueAt(modelRow, 0).toString();
                
                return manager.getReminderById(reminderId);
    }
    private boolean saveChanges(){
        
        try{
            
            ReminderDashboard.saveReminderData();
            
            return true;
        } catch (IOException ex){
            
            JOptionPane.showMessageDialog(
            this,
            "Unable to save changes.\n"
            + ex.getMessage(),
            "File Error",
            JOptionPane.ERROR_MESSAGE);
            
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
        // TODO add your handling code here:
        
        Reminder existing = getSelectedReminder();
        
        if (existing == null){
            return;
        }
        
        JTextField foodNameField = new JTextField(existing.getFoodName());
        
        JTextField foodIdField = new JTextField(existing.getFoodItemId());
         
        JTextField expiryField = new JTextField(existing.getExpiryDate().toString());
          
        JTextField daysField = new JTextField(String.valueOf(existing.getDaysBeforeExpiry()));
        
        JComboBox<String> typeBox = new JComboBox<>(new String[]{
            "Expiry Reminder",
            "Urgent Reminder"
        });
        
        typeBox.setSelectedItem(
        existing.getReminderType());
        
        JPanel panel = new JPanel(
        new GridLayout(0, 2, 8, 8));
        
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
        
        int answer = JOptionPane.showConfirmDialog(
        this,
        panel,
        "Update Reminder",
        JOptionPane.OK_CANCEL_OPTION,
        JOptionPane.PLAIN_MESSAGE);
        
        if (answer != JOptionPane.OK_OPTION){
            return;
        }
        
        try{
            
            String foodId = foodIdField.getText().trim();
            
            String foodName = foodNameField.getText().trim();
            
            LocalDate expiryDate = LocalDate.parse(expiryField.getText().trim());
            
            int days = Integer.parseInt(daysField.getText().trim());
            
            String type = (String) typeBox.getSelectedItem();
            
            if (foodId.isEmpty() || foodName.isEmpty()){
                
                JOptionPane.showMessageDialog(
                this,
                "Food ID and food name are required.");
                
                return;
            }
            
            if (days < 0 || days > 365){
                
                JOptionPane.showMessageDialog(
                this,
                "Reminder days must be betweeen 0 and 365.");
                
                return;
            }
            
            Reminder updatedReminder;
            
            if ("Urgent Reminder".equals(type)){
                
                updatedReminder = new UrgentReminder(
                existing.getReminderId(),
                foodId,
                foodName,
                expiryDate,
                existing.getCreatedDate(),
                days);
            
            }else{
                
                updatedReminder = new ExpiryReminder(
                existing.getReminderId(),
                foodId,
                foodName,
                expiryDate,
                existing.getCreatedDate(),
                days);
            }
            
            if (manager.updateReminder(
            existing.getReminderId(),
            updatedReminder)){
                
                if (saveChanges()){
                    
                    refreshTable();
                    
                    JOptionPane.showMessageDialog(
                    this,
                    "Reminder updated successfully.");
                    
                }else{
                    
                    manager.updateReminder(
                    existing.getReminderId(),
                    existing);
                    
                    refreshTable();
                    
                }
            }
               
            
        } catch (DateTimeParseException ex) {
            
            JOptionPane.showMessageDialog(
            this,
            "Invalid date. Please use YYYY-MM-DD.",
            "invalid Date",
            JOptionPane.ERROR_MESSAGE);
            
            
        }catch (NumberFormatException ex){
            
            JOptionPane.showMessageDialog(
            this,
            "Please enter a valid number of days.",
            "Invalid Input",
            JOptionPane.ERROR_MESSAGE);
            
           
        } catch (IllegalArgumentException ex){
            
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
        // TODO add your handling code here:
        
        Reminder reminder = getSelectedReminder();
        
        if (reminder == null){
            return;
        }
        
        if (reminder.isDismissed()){
            
            JOptionPane.showMessageDialog(
            this,
            "This reminder has already been dismissed.");
            
            return;
            
        }
        
        int answer = JOptionPane.showConfirmDialog(
        this,
        "Dismiss the expiry alert for"
        + reminder.getFoodName() + "?",
        "Confirm Dismiss",
        JOptionPane.YES_NO_OPTION);
        
        if(answer != JOptionPane.YES_OPTION){
            return;
        }
        
        if (manager.dismissReminder(
        reminder.getReminderId())){
            
            if(saveChanges()){
                
                refreshTable();
                
                JOptionPane.showMessageDialog(
                this,
                "Reminder dismissed successfully.");
                
            }else{
                
                reminder.setDismissed(false);
                
                refreshTable();
                
            }
        }
    
    }//GEN-LAST:event_btnDismissedReminderActionPerformed

    private void btnDeleteReminderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteReminderActionPerformed
        // TODO add your handling code here:
        
        Reminder reminder = getSelectedReminder();
        
        if(reminder == null){
            return;
        }
        
        int answer = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to delete the reminder for "
        + reminder.getFoodName() + "?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);
        
        if (answer != JOptionPane.YES_OPTION){
            return;
        }
        if (manager.deleteReminder(
        reminder.getReminderId())){
            
            if(saveChanges()){
                
                refreshTable();
                
                JOptionPane.showMessageDialog(
                this,
                "Reminder deleted successfully.");
                
                
            }else{
                
                manager.addReminder(reminder);
                
                refreshTable();
            }
        }
    }//GEN-LAST:event_btnDeleteReminderActionPerformed

    private void btnDisplayAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDisplayAllActionPerformed
        // TODO add your handling code here:
        TFSearchReminder.setText("");
        
        useDefaultView = false;
        
        displayReminders(manager.getAllReminder());
    }//GEN-LAST:event_btnDisplayAllActionPerformed

    private void btnSearchReminderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchReminderActionPerformed
        // TODO add your handling code here:
        useDefaultView = false;
        
        refreshTable();
        
        if (tableModel.getRowCount() == 0){
            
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
