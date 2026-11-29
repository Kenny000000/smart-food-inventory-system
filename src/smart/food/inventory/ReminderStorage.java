/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smart.food.inventory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Properties;

/**
 *
 * @author emoshiogweomokhudu
 */
public class ReminderStorage implements FileStorage {
    
    private final Path file;
    
    public ReminderStorage(){
        
        file = Paths.get(
               System.getProperty("user.home"),
               "SmartFoodInventorySystem",
               "reminders.properties");
    }
    
    @Override
    public void save(ReminderManager manager,
            ReminderPreferences preferences)
            throws IOException{
        
        Properties data = new Properties();
        
        ArrayList<Reminder> reminders = 
                manager.getAllReminder();
        
        data.setProperty("totalReminders",
                String.valueOf(reminders.size()));
    
    
    for (int i = 0; i < reminders.size(); i++){
    
    Reminder reminder = reminders.get(i);
    
    String prefix = "reminder." +i+ ".";
     
    data.setProperty(prefix + "id",
    reminder.getReminderId());
    
    data.setProperty(prefix + "foodId",
            reminder.getFoodItemId());
    
    data.setProperty(prefix + "foodName",
            reminder.getFoodName());
    
    data.setProperty(prefix + "expiryDate",
            reminder.getExpiryDate().toString());
    
    data.setProperty(prefix + "createdDate",
            reminder.getCreatedDate().toString());
    
    data.setProperty(prefix + "daysBeforeExpiry",
            String.valueOf(
            reminder.getDaysBeforeExpiry()));
    
    data.setProperty(prefix + "type",
            reminder.getReminderType());
    
    data.setProperty(prefix + "dismissed",
            String.valueOf(reminder.isDismissed()));
            }
    
    data.setProperty("defaultReminderDays",
            String.valueOf(
                   preferences.getDefaultReminderDays()));
    
     data.setProperty("prioritiseUrgent",
            String.valueOf(
                   preferences.isPrioritiseUrgent()));
     
       data.setProperty("defaultReminderView",
            String.valueOf(
                   preferences.getDefaultReminderView()));
       
       Files.createDirectories(file.getParent());
       
       try(OutputStream output =
               Files.newOutputStream(file)){
           
           data.store(output, "Food Reminder Data");
       }
    
}
    
@Override
public void load(ReminderManager manager,
        ReminderPreferences preferences)
        throws IOException{
    
    if (Files.notExists(file)){
        return;
}

Properties data = new Properties();

 try(InputStream input =
        Files.newInputStream(file)){
        
        data.load(input);
}
 
 ReminderManager loadManager =
         new ReminderManager();
 try{
     int total = Integer.parseInt(
             data.getProperty("totalReminders", "0"));
     if (total < 0){
        throw new IllegalArgumentException(
        "Invalid reminder count.");
}
 for (int i = 0; i < total; i++){
 String prefix = "reminder." +i+ ".";
 
 String id =
         data.getProperty(prefix + "id");
 
  String foodId =
         data.getProperty(prefix + "foodId");
 
 
  String foodName =
         data.getProperty(prefix + "foodName");
 
 LocalDate expiryDate = LocalDate.parse(
 data.getProperty(prefix + "expiryDate"));
 
 LocalDate createdDate = LocalDate.parse(
 data.getProperty(prefix + "createdDate"));
 
 int daysBeforeExpiry = Integer.parseInt(
          data.getProperty(
          prefix + "daysBeforeExpiry"));
 
 String type = 
         data.getProperty(prefix + "type",  "").trim();
 
 boolean dismissed = Boolean.parseBoolean(
          data.getProperty(prefix + "dismissed"));
 
 Reminder reminder;
 
 if ("Urgent Reminder". equalsIgnoreCase(type)){
      reminder = new UrgentReminder(
        id, foodId, foodName,
        expiryDate, createdDate,
        daysBeforeExpiry);
     
} else if ("Expiry Reminder".equalsIgnoreCase(type)){
 
 reminder = new ExpiryReminder(
         id, foodId, foodName,
         expiryDate, createdDate,
         daysBeforeExpiry);
} else{
 throw new IllegalArgumentException(
          "Invalid reminder type:[" + type +"]");
}
 reminder.setDismissed(dismissed);
 
 if (!loadManager.addReminder(reminder)){
 throw new IllegalArgumentException(
 "Duplicate reminder ID.");
}
}
 ReminderPreferences loadPreferences =
         new ReminderPreferences(
         Integer.parseInt(data.getProperty(
         "defaultReminderDays", "3")),
                 
        Boolean.parseBoolean(data.getProperty(
                "prioritiseUrgent", "true")),
                 
        data.getProperty(
                "defaultReminderView",
                 "All Reminders"));
 
 
 for (Reminder reminder : manager.getAllReminder()){
 
      manager.deleteReminder(
      reminder.getReminderId());
 
}
 for (Reminder reminder :
         loadManager.getAllReminder()){
         
          manager.addReminder(reminder);
}
 preferences.setDefaultReminderDays(
 loadPreferences.getDefaultReminderDays());
 
 preferences.setPrioritiseUrgent(
 loadPreferences.isPrioritiseUrgent());
 
 preferences.setDefaultReminderView(
 loadPreferences.getDefaultReminderView());
                 
 
 
}catch (RuntimeException ex){
    
 ex.printStackTrace();
 
 throw new IOException(
  "Unable to read saved reminder data."
   +ex.getMessage(), ex);
 
}
    
}

public Path getFile(){
    return file;
}
}

