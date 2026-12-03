/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reminders;

import java.time.LocalDate;

/**
 * Represents a high-priority food expiry reminder.
 * Inherits common attributes and methods from the Reminder class
 * while providing its own alert messages and priority level.
 * @author emoshiogweomokhudu
 */
public class UrgentReminder extends Reminder {
    
     public UrgentReminder(String reminderId, String foodItemId,String foodName,LocalDate expiryDate, LocalDate createdDate, int daysBeforeExpiry){
         
         // Calls the parent class constructor to initialise reminder details
         super(reminderId, foodItemId, foodName, expiryDate, createdDate, daysBeforeExpiry);
         
     }
      // Overrides the parent method to identify the reminder type
     @Override 
     public String getReminderType(){
         return "Urgent Reminder";
     }
     
     // Overrides the parent method to generate an urgent alert message
    // Demonstrates polymorphism through method overriding
     @Override
     public String getAlertMessage(){
         
         // Checks whether the food has already expired
         if (getDaysRemaining() < 0){
             return "URGENT: " + getFoodName()
                     + "has already expired!";
         }
         // Displays an urgent message with the remaining days until expiry
         return "URGENT: " + getFoodName()
                 + "expires in"
                 + getDaysRemaining() + "day(s)!";
         
     }
     // Returns a higher priority than standard expiry reminders
    // Allows urgent reminders to be displayed first when prioritisation is enabled
     @Override
     public int getPriority(){
         return 2;
     }
    
    
    
}
