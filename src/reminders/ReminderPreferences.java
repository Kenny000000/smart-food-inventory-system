/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reminders;

/**
 * Stores the user's customised reminder preferences.
 * Controls how reminders are created, prioritised and displayed.
 *
 * @author emoshiogweomokhudu
 */
public class ReminderPreferences {
    
    private int defaultReminderDays;
    private boolean prioritiseUrgent;
    private String defaultReminderView;
    
    // Default constructor initialises the original reminder settings
    public ReminderPreferences(){
        defaultReminderDays = 3;
        prioritiseUrgent = true;
        defaultReminderView = "All Reminders";
        
    }
    
    public ReminderPreferences(int defaultReminderDays, boolean prioritiseUrgent, String defaultReminderView ){
        
        // Uses setter methods to initialise and validate preferences
        setDefaultReminderDays(defaultReminderDays);
        setPrioritiseUrgent(prioritiseUrgent);
        setDefaultReminderView(defaultReminderView);
        
    }
    // Returns the default number of days before expiry
    public int getDefaultReminderDays() {
        return defaultReminderDays;
    }
    
    // Validates and updates the default reminder days
    public void setDefaultReminderDays(int defaultReminderDays) {
        
        // Prevents values outside the allowed range
        if(defaultReminderDays < 0 || defaultReminderDays > 365) {
            throw new IllegalArgumentException("Reminder days must be between 0 and 365.");
        }
        this.defaultReminderDays = defaultReminderDays;
    }

    // Checks whether urgent reminders should be prioritised
    public boolean isPrioritiseUrgent() {
        return prioritiseUrgent;
    }
    
    // Updates the user's urgent reminder preference
    public void setPrioritiseUrgent(boolean prioritiseUrgent) {
        this.prioritiseUrgent = prioritiseUrgent;
    }
    
    // Returns the user's preferred reminder view
    public String getDefaultReminderView() {
        return defaultReminderView;
    }
    
    // Validates and updates the user's preferred reminder view
    public void setDefaultReminderView(String defaultReminderView) {
        
        // Ensures only valid reminder views can be selected
        if(! "All Reminders".equals(defaultReminderView)
                && ! "Active Reminders".equals(defaultReminderView)
                && ! "Urgent Reminders".equals(defaultReminderView)){
            throw new IllegalArgumentException("Invalid reminder view.");
        }
        this.defaultReminderView = defaultReminderView;
    }
    
    // Restores the original default reminder settings
    public void resetPreferences(){
        defaultReminderDays = 3;
        prioritiseUrgent = true;
        defaultReminderView = "All Reminders";
    }
    
    // Overrides the toString method to return the user's
    // reminder preferences in a readable format
    @Override
    public String toString(){
        return "Default reminder days:" + defaultReminderDays
                + "\nPrioritise urgent: " + prioritiseUrgent
                +"\nDefault view: " + defaultReminderView;
    }
    
           
    
}
