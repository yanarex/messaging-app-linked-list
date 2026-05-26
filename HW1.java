
/*
Author: Tony Arrington
Email: Tarrington1029@my.fit.edu
Course: CSE2010
Section: 2
Description of this file: Houses the main method which scans the input from a file in order to 
take the messages.
*/
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
public class HW1 { 
   /**
    * The main method which scans the in a file and creates 3 people to store their singlylinkedlist
    */
   public static void main(final String[] args) throws FileNotFoundException {
      final File file = new File(args[0]);
      final Scanner scan = new Scanner(file);
      BufferedReader br = new BufferedReader(new FileReader(file));
      boolean opened = false;
      // Cretes the peoples text treads
      final Person Alice   = new Person();
      final Person Bob = new Person();
      final Person Carol = new Person();
      // Scans the event that the person wrote based on the first
      while (scan.hasNext()) { 
         String[] event = scan.nextLine().split(" ");
         // If the person wrote OpenAPP it will display notifcatios
         if (event[0].equals("OpenApp")) { 
            opened = true;
            System.out.println("Alice " + Alice.getNoti());
            System.out.println("Bob " + Bob.getNoti());
            System.out.println("Carol " + Carol.getNoti());
         } 
         // If the person sends a message it scans ther sender
         else if (event[0].equals("SendMessage")) {
            if (opened) { 
               final String time = event[1];
               final String person = event[2];
               String message = "";
               for (int x = 3; x < event.length; x++){
                  message = message + " " + event[x];
               }
               message = time + " me"  + message;
               // Then it adds the message to the persons linked list
               if (person.equals("Alice")){
                  Alice.sendMessage(message);
               } else if (person.equals("Bob")){
                  Bob.sendMessage(message);
               } else if (person.equals("Carol")){
                  Carol.sendMessage(message);
               } 
            }
         }
         // If the person recives a message, the person first gets a notifactions
         // Can only recive messages if the app is closed
         else if (event[0].equals("ReceiveMessage")){
            if (!opened){
               final String time = event[1];
               final String person = event[2];
               String message = "";
               for (int x = 3; x < event.length; x++){
                  message = message + " " + event[x];
               }     
               message = time + " " + person + message;
               if (person.equals("Alice")){
                  Alice.newNoti();
                  System.out.println("NotifyUser Alice");
                  Alice.receiveMessage(message);
               } else if (person.equals("Bob")){
                  Bob.newNoti();
                  System.out.println("NotifyUser Bob");
                  Bob.receiveMessage(message);
               } else if (person.equals("Carol")){
                  Carol.newNoti();
                  System.out.println("NotifyUser Carol");
                  Carol.receiveMessage(message);
               } 
            }
         }
         // If the person whats the delete a message the time and the sender is scanned through
         else if (event[0].equals("DeleteMessage")){
            final String time = event[1];
            final String person = event[2];
            String message = "";
               for (int x = 3; x < event.length; x++){
                  message = message + " " + event[x];
               }
               message = time + " " + person  + message;
            // The function to delete their message from the linked list is not completed
            if (person.equals("Alice")){
               Alice.DeleteMessage(message);
            } else if (person.equals("Bob")){
               Bob.DeleteMessage(message);
            } else if (person.equals("Carol")){
               Carol.DeleteMessage(message);
            } 
         }
         // Displays the entire conversation with the contact picked (Not competed)
         else if (event[0].equals("DisplayConversation")){
            final String person = event[1];
            if (person.equals("Alice")){
               Alice.DisplayConversation();
            } else if (person.equals("Bob")){
               Bob.DisplayConversation();
            } else if (person.equals("Carol")){
               Carol.DisplayConversation();
            }
         }
         // Closes the app so that messages can be recived again
         else if (event[0].equals("CloseApp")){
            opened = false;
         }
      }
   }
}
