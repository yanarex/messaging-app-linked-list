/*
Author: Tony Arrington
Email: Tarrington1029@my.fit.edu
Course: CSE2010
Section: 2
Description of this file: Keeps the persons class which holds the SinglyLinkedList and the notifications
of whoever the person was delcared in HW1.java
*/
public class Person { 
   private SinglyLinkedList<String> messages = new SinglyLinkedList<String>();
   private int noti = 0;
   public Person() {
   }
   /*
    * Will return the pointer to the Singlylinkedlist so that other methods can access it
    */
   public SinglyLinkedList<String> getList(){
      return messages;
   }
   /**
    * Adds a message to the Singlylinked list in between other messages depending on the time which is in the message
    * @param text The text that needs to be added into the singlylinkedlist
    */
   public void receiveMessage(final String text) { 
       messages.add(text);
   }
   /**
    * Adds a message to the Singlylinked list and desplays the list. Also will remove any notifications after displaying the list
    *@param text The text that needs to be added into the singlylinkedlist
    */
   public void sendMessage(final String text) { 
      messages.add(text);
      DisplayConversation();
      removeNoti();
   }
   /*
    * Displays the entire conversation of messages while removing the notifications
    */
   public void DisplayConversation() { 
      messages.printList();
      removeNoti();
   }
   /**
    * Deletes a message from the list using the time that was inputed
    * @param time The time that needs to be searched for in order to delete a message matching the time
    */
   public void DeleteMessage(final String time) {
      messages.delete(time);
      DisplayConversation();
   }
   /*
    * Returns the amount of notifactions for a person
    */
   public int getNoti() {
      return noti;
   }
   /* 
    * Adds a notifaction for a person
    */
   public void newNoti() {
      noti += 1;
   }
   /*
    * Removes all notifations and sets the number back to 0+
    */
   public void removeNoti(){
      noti = 0;
   }
}
