/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reminders;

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
 * Handles the permanent storage of food expiry reminders
 * and user preferences.
 * Implements the FileStorage interface to provide
 * file reading and writing functionality.
 * @author emoshiogweomokhudu
 */
public class ReminderStorage implements FileStorage {
    
    // Stores the location of the reminder data file
    private final Path file;
    
    public ReminderStorage(){
        
        // Uses the computer's home directory to store the file
        file = Paths.get(
               System.getProperty("user.home"),
               "SmartFoodInventorySystem",
               "reminders.properties");
    }
    
    // FILE WRITING: Saves reminders and preferences to a file
    // Implements the save method from the FileStorage interface
    @Override
    public void save(ReminderManager manager,
            ReminderPreferences preferences)
            throws IOException{
        
        // Stores reminder information as key-value pairs
        Properties data = new Properties();
        
        // Retrieves all reminder objects from the manager
        ArrayList<Reminder> reminders = 
                manager.getAllReminder();
        
        // Stores the total number of reminders in the file
        data.setProperty("totalReminders",
                String.valueOf(reminders.size()));
    
    // Loops through the ArrayList to save each reminder
    for (int i = 0; i < reminders.size(); i++){
    
    Reminder reminder = reminders.get(i);
    
    // Creates a separate prefix for each reminder record
    String prefix = "reminder." +i+ ".";
    
    // Saves the reminder's individual attributes
    data.setProperty(prefix + "id",
    reminder.getReminderId());
    
    data.setProperty(prefix + "foodId",
            reminder.getFoodItemId());
    
    data.setProperty(prefix + "foodName",
            reminder.getFoodName());
    
    // Converts dates into strings for file storage
    data.setProperty(prefix + "expiryDate",
            reminder.getExpiryDate().toString());
    
    data.setProperty(prefix + "createdDate",
            reminder.getCreatedDate().toString());
    
    data.setProperty(prefix + "daysBeforeExpiry",
            String.valueOf(
            reminder.getDaysBeforeExpiry()));
    
    // Saves the reminder type so the correct subclass
    // can be recreated when loading the data
    data.setProperty(prefix + "type",
            reminder.getReminderType());
    
   // Saves whether the reminder has been dismissed
    data.setProperty(prefix + "dismissed",
            String.valueOf(reminder.isDismissed()));
            }
    
   // Saves the user's customised reminder preferences
    data.setProperty("defaultReminderDays",
            String.valueOf(
                   preferences.getDefaultReminderDays()));
    
     data.setProperty("prioritiseUrgent",
            String.valueOf(
                   preferences.isPrioritiseUrgent()));
     
       data.setProperty("defaultReminderView",
            String.valueOf(
                   preferences.getDefaultReminderView()));
       
       // Creates the storage directory if it does not exist
       Files.createDirectories(file.getParent());
       
       // Writes reminder data and preferences to the file
       // Try-with-resources automatically closes the output stream
       try(OutputStream output =
               Files.newOutputStream(file)){
           
           data.store(output, "Food Reminder Data");
       }
    
}

 // FILE READING: Loads previously saved reminders and preferences
 // Implements the load method from the FileStorage interface    
@Override
public void load(ReminderManager manager,
        ReminderPreferences preferences)
        throws IOException{
    
    // Checks whether a saved file exists before reading it
    if (Files.notExists(file)){
        return;
}

Properties data = new Properties();

  // Reads the previously saved data from the properties file
  // Automatically closes the input stream after reading
try(InputStream input =
        Files.newInputStream(file)){
     
     data.load(input);
}
// Creates a temporary manager to store and validate loaded reminders
ReminderManager loadManager =
        new ReminderManager();

try{
    
    // Retrieves the total number of saved reminders
    int total = Integer.parseInt(
            data.getProperty("totalReminders", "0"));
     
     // Prevents invalid negative reminder counts
     if (total < 0){
         throw new IllegalArgumentException(
                 "Invalid reminder count.");
}
 // Loops through the saved data to recreate each reminder
 for (int i = 0; i < total; i++){
     String prefix = "reminder." +i+ ".";
 
 // Retrieves the saved reminder ID
     String id =
             data.getProperty(prefix + "id");
 
 // Retrieves the associated food item information
     String foodId =
             data.getProperty(prefix + "foodId");
 
 
     String foodName =
             data.getProperty(prefix + "foodName");
 
 // Converts saved date strings back into LocalDate objects
 LocalDate expiryDate = LocalDate.parse(
 data.getProperty(prefix + "expiryDate"));
 
 LocalDate createdDate = LocalDate.parse(
 data.getProperty(prefix + "createdDate"));
 
 // Converts the saved reminder days into an integer
 int daysBeforeExpiry = Integer.parseInt(
          data.getProperty(
          prefix + "daysBeforeExpiry"));

 // Retrieves the saved reminder type 
 String type = 
         data.getProperty(prefix + "type",  "").trim();
 
 // Restores the saved dismissal status
 boolean dismissed = Boolean.parseBoolean(
          data.getProperty(prefix + "dismissed"));
 
 // Uses the parent Reminder type to hold different
// subclass objects, demonstrating polymorphism
 Reminder reminder;
 
 // Recreates an UrgentReminder object based on its saved type
 if ("Urgent Reminder". equalsIgnoreCase(type)){
      reminder = new UrgentReminder(
        id, foodId, foodName,
        expiryDate, createdDate,
        daysBeforeExpiry);

 // Recreates an ExpiryReminder object based on its saved type
} else if ("Expiry Reminder".equalsIgnoreCase(type)){
 
 reminder = new ExpiryReminder(
         id, foodId, foodName,
         expiryDate, createdDate,
         daysBeforeExpiry);
} else{

   // Handles invalid reminder types found in the file
 throw new IllegalArgumentException(
          "Invalid reminder type:[" + type +"]");
}
 // Applies the reminder's previously saved dismissal status
 reminder.setDismissed(dismissed);
 
 // Adds the loaded reminder to the temporary manager
// Prevents duplicate reminder IDs from being loaded
 if (!loadManager.addReminder(reminder)){
 throw new IllegalArgumentException(
 "Duplicate reminder ID.");
}
}
 // Retrieves and validates the user's saved preferences
// Uses default values if preferences are missing from the file
 ReminderPreferences loadPreferences =
         new ReminderPreferences(
         Integer.parseInt(data.getProperty(
         "defaultReminderDays", "3")),
                 
        Boolean.parseBoolean(data.getProperty(
                "prioritiseUrgent", "true")),
                 
        data.getProperty(
                "defaultReminderView",
                 "All Reminders"));
 
 
 // Removes existing reminders before restoring saved data
 // Prevents duplicate records from remaining in the manager
 for (Reminder reminder : manager.getAllReminder()){
 
      manager.deleteReminder(
      reminder.getReminderId());
 
}
 // Transfers the validated reminders to the shared manager
 for (Reminder reminder :
         loadManager.getAllReminder()){
         
          manager.addReminder(reminder);
}
 // Restores the user's saved default reminder days
 preferences.setDefaultReminderDays(
 loadPreferences.getDefaultReminderDays());
 
 // Restores the urgent reminder priority preference
 preferences.setPrioritiseUrgent(
 loadPreferences.isPrioritiseUrgent());
 
 // Restores the user's preferred reminder view
 preferences.setDefaultReminderView(
 loadPreferences.getDefaultReminderView());
                 
 
 
}catch (RuntimeException ex){
 
 // Prints error details to assist with debugging
 ex.printStackTrace();
 
 // Converts invalid saved data errors into an IOException
 // so the calling class can handle the file-loading error
 throw new IOException(
  "Unable to read saved reminder data."
   +ex.getMessage(), ex);
 
}
    
}
// Returns the location of the reminder storage file
public Path getFile(){
    return file;
}
}

