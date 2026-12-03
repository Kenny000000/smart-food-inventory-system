/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reminders;

import java.util.ArrayList;
import java.util.Locale;

/**
 * Manages food expiry reminders using an ArrayList.
 * Allows users to add, display, search, update,
 * dismiss and delete reminders.
 * @author emoshiogweomokhudu
 */
public class ReminderManager {
    
    // Stores both expiry and urgent reminder objects
    private final ArrayList<Reminder> reminders;
    
     // Constructor creates an empty ArrayList
    public ReminderManager(){
        reminders = new ArrayList<>();
    }
    // ADD: Adds a new reminder to the ArrayList
    public boolean addReminder(Reminder reminder){
        
        // Prevents null objects from being added
        if (reminder == null){
            return false;
        }
         // Checks for duplicate reminder IDs
        if (getReminderById(reminder.getReminderId()) != null){
            return false;
        }
        
        // Adds the reminder and confirms it was successful
        reminders.add(reminder);
        return true;
    }
     // DISPLAY: Returns a copy of all stored reminders
    public ArrayList<Reminder> getAllReminder(){
        return new ArrayList<>(reminders);
    }
     // Searches for a reminder using its unique ID
    public Reminder getReminderById(String reminderId){
        
        for(Reminder reminder : reminders){
            
            if (reminder.getReminderId()
                    .equalsIgnoreCase(reminderId)){
                
                return reminder;
            }
        }
        // Returns null if no reminder is found
        return null;
    }
// SEARCH: Finds reminders matching the user's search input
public ArrayList<Reminder> searchReminders(String keyword){
    
    // Creates a separate ArrayList to store matching reminders
    ArrayList<Reminder> results = new ArrayList<>();
    
    // Handles null search input
    if (keyword == null){
        keyword = "";
    }
    // Makes the search case-insensitive
    keyword = keyword.trim().toLowerCase(Locale.ROOT);
        
        // Searches by food name, food ID or reminder ID
        for (Reminder reminder : reminders){
            
            if(reminder.getFoodName().toLowerCase(Locale.ROOT)
                .contains(keyword)
                || reminder.getFoodItemId()
                        .toLowerCase(Locale.ROOT).contains(keyword)
                || reminder.getReminderId()
                        .toLowerCase(Locale.ROOT).contains(keyword)) {
                
                // Adds matching reminders to the search results
                results.add(reminder);
            }
        }
        return results;
    }
    // UPDATE: Replaces an existing reminder with updated details
public boolean updateReminder(String reminderId, Reminder updatedReminder){
    
    // Checks that the ID and updated object are valid
    if(reminderId == null  || updatedReminder == null){
        return false;
    }
      // Ensures the updated reminder keeps the same ID
    if(!reminderId.equalsIgnoreCase(updatedReminder.getReminderId())){
       return false;
                        
    }      
       // Loops through the ArrayList to find the reminder
    for(int i = 0; i <reminders.size(); i++){
        
        Reminder existing = reminders.get(i);
        
        if(reminderId.equalsIgnoreCase(existing.getReminderId())){
            
            // Preserves the original dismissal status
            updatedReminder.setDismissed(existing.isDismissed());
            
            // Replaces the existing reminder with the updated object
            reminders.set(i, updatedReminder);
            return true;
        }
            
        }
    return false;
            
}
// DELETE: Removes a selected reminder from the ArrayList
public boolean deleteReminder(String reminderId){
    
     // Finds the reminder using its unique ID
    Reminder reminder = getReminderById(reminderId);
    
    // Removes the reminder if it exists in the ArrayList
    if (reminder != null){
        reminders.remove(reminder);
        return true;
    }
    
    // Returns false if the reminder could not be found
    return false;
}
// DISMISS: Stops alerts without deleting the reminder
public boolean dismissReminder(String reminderId){
     
    // Finds the reminder using its unique ID
     Reminder reminder = getReminderById(reminderId);
     
     if(reminder != null){
         
         // Updates the dismissal status while keeping the record
         reminder.setDismissed(true);
         return true;
         
     }
     return false;
   
}

// Retrieves reminders that currently require an expiry alert
public ArrayList<Reminder> getDueReminders(){
    
    // Stores reminders that are currently due
    ArrayList<Reminder> dueReminders = new ArrayList<>();
    
    for (Reminder reminder : reminders){
        
         // Checks whether the reminder requires an alert
        if (reminder.isAlertDue()){
            dueReminders.add(reminder);
        }
    }
    
    // Returns all reminders that currently require an alert
    return dueReminders;
}
// Filters reminders according to their current status
public ArrayList<Reminder> filterByStatus(String status){
    
     // Creates an ArrayList for the filtered results
    ArrayList<Reminder> results = new ArrayList<>();
    
    // Returns all reminders if no specific status is selected
    if(status == null || status.equalsIgnoreCase("All Reminders")){
        return getAllReminder();
    }
    // Finds reminders that match the selected status
    for (Reminder reminder : reminders){
        
        if(reminder.getStatus().equalsIgnoreCase(status)){
            results.add(reminder);
        }
    }
    return results;
}

 // Counts the number of reminders with a particular status
public int countByStatus(String status){
    return filterByStatus(status).size();
}

 // Returns the total number of reminders in the ArrayList
public int getTotalReminder(){
    return reminders.size();
}
}


     


    
   
    

