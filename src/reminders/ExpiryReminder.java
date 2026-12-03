/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reminders;

import java.time.LocalDate;

/**
 * Represents a standard food expiry reminder.
 * Inherits common attributes and methods from the Reminder class.
 *
 * @author emoshiogweomokhudu
 */
public class ExpiryReminder extends Reminder {
    
    
    // Constructor initialises a standard expiry reminder
     public ExpiryReminder(String reminderId, String foodItemId,String foodName,LocalDate expiryDate, LocalDate createdDate, int daysBeforeExpiry){
         
         // Calls the parent class constructor to initialise reminder details
         super(reminderId, foodItemId, foodName, expiryDate, createdDate, daysBeforeExpiry);
     }
     // Overrides the parent method to return the reminder type
     @Override
     public String getReminderType(){
         return "Expiry Reminder";
     }
     
    // Overrides the parent method to generate an expiry alert message
    // Demonstrates polymorphism through method overriding
     @Override 
     public String getAlertMessage(){
         
         // Checks whether the food has already expired
         if (getDaysRemaining() < 0){
             return getFoodName() + "has expired.";
         }
         
         // Displays the number of days remaining before expiry
         return getFoodName() + "expires in"
                 + getDaysRemaining() + "day(s).";
     }
     
    // Returns the priority level for a standard expiry reminder
    // Standard reminders have a lower priority than urgent reminders
     @Override
     public int getPriority(){
            return 1;
         }
     }
    

