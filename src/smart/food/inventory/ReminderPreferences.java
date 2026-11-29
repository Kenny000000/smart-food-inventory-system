/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smart.food.inventory;

/**
 * Stores the user's customised reminder preferences.
 * Controls how reminders are created, prioritised and displayed.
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
        
        setDefaultReminderDays(defaultReminderDays);
        setPrioritiseUrgent(prioritiseUrgent);
        setDefaultReminderView(defaultReminderView);
        
    }

    public int getDefaultReminderDays() {
        return defaultReminderDays;
    }

    public void setDefaultReminderDays(int defaultReminderDays) {
        
        if(defaultReminderDays < 0 || defaultReminderDays > 365) {
            throw new IllegalArgumentException("Reminder days must be between 0 and 365.");
        }
        this.defaultReminderDays = defaultReminderDays;
    }

    public boolean isPrioritiseUrgent() {
        return prioritiseUrgent;
    }

    public void setPrioritiseUrgent(boolean prioritiseUrgent) {
        this.prioritiseUrgent = prioritiseUrgent;
    }

    public String getDefaultReminderView() {
        return defaultReminderView;
    }

    public void setDefaultReminderView(String defaultReminderView) {
        
        if(! "All Reminders".equals(defaultReminderView)
                && ! "Active Reminders".equals(defaultReminderView)
                && ! "Urgent Reminders".equals(defaultReminderView)){
            throw new IllegalArgumentException("Invalid reminder view.");
        }
        this.defaultReminderView = defaultReminderView;
    }
    
    public void resetOreferences(){
        defaultReminderDays = 3;
        prioritiseUrgent = true;
        defaultReminderView = "All Reminder";
    }
    @Override
    public String toString(){
        return "Default reminder days" + defaultReminderDays
                + "\nPrioritise urgent: " + prioritiseUrgent
                +"\nDefault view: " + defaultReminderView;
    }
    
           
    
}
