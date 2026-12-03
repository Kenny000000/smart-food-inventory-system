/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reminders;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


/**
 *
 * Abstract parent class containing common attributes
 * and methods for different types of food expiry reminders.
 * @author emoshiogweomokhudu
 */
public abstract class Reminder {
    
    private final String reminderId;
    private final String foodItemId;
    private final String foodName;
    private final LocalDate expiryDate;
    private final LocalDate createdDate;
    private final int daysBeforeExpiry;
    private boolean dismissed;
    
    public Reminder(String reminderId, String foodItemId,String foodName,LocalDate expiryDate, LocalDate createdDate, int daysBeforeExpiry){
        
// Validates that required text fields are not empty
        if (reminderId == null || reminderId.trim().isEmpty()
                || foodItemId == null || foodItemId.trim().isEmpty()
                || foodName == null || foodName.trim().isEmpty()){
            throw new IllegalArgumentException("Reminder ID, food ID and food name are required.");
        }
        
         // Ensures that both dates have been provided
        if (expiryDate == null || createdDate == null){
            throw new IllegalArgumentException("Dates cannot be empty.");
        }
        
        // Prevents negative reminder days from being entered
        if (daysBeforeExpiry < 0){
            throw new IllegalArgumentException("Reminder days cannot be negative.");
            
        }
        
        // Assigns the validated values to the object's attributes
        this.reminderId = reminderId;
        this.foodItemId = foodItemId;
        this.foodName = foodName;
        this.expiryDate = expiryDate;
        this.createdDate = createdDate;
        this.daysBeforeExpiry = daysBeforeExpiry;
        // New reminders are not dismissed by default
        this.dismissed = false;
            
        
    }
    


    public String getReminderId() {
        return reminderId;
    }

    public String getFoodItemId() {
        return foodItemId;
    }

    public String getFoodName() {
        return foodName;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public int getDaysBeforeExpiry() {
        return daysBeforeExpiry;
    }

    public boolean isDismissed() {
        return dismissed;
    }
    
    // Updates the dismissal status of the reminder
    public void setDismissed(boolean dismissed) {
        this.dismissed = dismissed;
    }
    
    // Calculates the date when the expiry alert should begin
    // by subtracting the selected days from the expiry date
    public LocalDate getReminderDate(){
        return expiryDate.minusDays(daysBeforeExpiry);
    }
    
    // Calculates the number of days remaining before expiry
    // LocalDate.now() automatically retrieves today's date
    public long getDaysRemaining(){
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        
    }
    
    public String getStatus(){
        LocalDate today = LocalDate.now();
        
        if (dismissed){
            return "Dismissed";
        }
        if (expiryDate.isBefore(today)){
            return "Expired";
        }
        if (! today.isBefore(getReminderDate())){
            return "Expiring Soon";
        }
        return "Active";
    }
    
    // Checks whether an expiry alert should be displayed
    // Dismissed reminders do not generate alerts
    public boolean isAlertDue(){
        return !dismissed
                && !LocalDate.now().isBefore(getReminderDate());
    }
    
    // Allows each reminder type to provide its own behaviour
    
    public abstract String getReminderType();
    
    public abstract String getAlertMessage();
    
    public abstract int getPriority();
    
}
