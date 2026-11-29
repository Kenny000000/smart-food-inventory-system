/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smart.food.inventory;

import java.time.LocalDate;

/**
 *
 * @author emoshiogweomokhudu
 */
public class UrgentReminder extends Reminder {
    
     public UrgentReminder(String reminderId, String foodItemId,String foodName,LocalDate expiryDate, LocalDate createdDate, int daysBeforeExpiry){
         
         super(reminderId, foodItemId, foodName, expiryDate, createdDate, daysBeforeExpiry);
         
     }
     
     @Override 
     public String getReminderType(){
         return "Urgent Reminder";
     }
     
     @Override
     public String getAlertMessage(){
         
         if (getDaysRemaining() < 0){
             return "URGENT: " + getFoodName()
                     + "has already expired!";
         }
         return "URGENT: " + getFoodName()
                 + "expires in"
                 + getDaysRemaining() + "day(s)!";
         
     }
     
     @Override
     public int getPriority(){
         return 2;
     }
    
    
    
}
