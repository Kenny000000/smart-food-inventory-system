/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package smart.food.inventory;

import java.io.IOException;

/**
 *
 * Defines the methods required for saving and loading
 * reminder data and user preferences.
 * Implemented by the ReminderStorage class.
 * @author emoshiogweomokhudu
 */
public interface FileStorage {
    
     // Defines the method for saving reminders and preferences to a file
    // Throws an IOException if an error occurs while writing data
    void save(ReminderManager manager,
            ReminderPreferences preferences)
            throws IOException;
            
    // Defines the method for loading previously saved reminders and preferences
    // Throws an IOException if an error occurs while reading data
            void load(ReminderManager manager,
                    ReminderPreferences preferences)
                    throws IOException;
    
}
