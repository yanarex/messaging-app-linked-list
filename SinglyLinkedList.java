
/*
Author: Tony Arrington
Email: Tarrington1029@my.fit.edu
Course: CSE2010
Section: 2
Description of this file: Houses the SinglyLinkedList class which holds a list of all the messages
with the times in each message
*/
public class SinglyLinkedList<E> implements Cloneable {
  //---------------- nested Node class ----------------
  /**
   * Node of a singly linked list, which stores a reference to its
   * element and to the subsequent node in the list (or null if this
   * is the last node).
   */
  private static class Node<E> {

    /** The element stored at this node */
    private E element;            // reference to the element stored at this node

    /** A reference to the subsequent node in the list */
    private Node<E> next;         // reference to the subsequent node in the list

    /**
     * Creates a node with the given element and next node.
     *
     * @param e  the element to be stored
     * @param n  reference to a node that should follow the new node
     */
    public Node(E e, Node<E> n) {
      element = e;
      next = n;
    }

    // Accessor methods
    /**
     * Returns the element stored at the node.
     * @return the element stored at the node
     */
    public E getElement() { return element; }

   } //----------- end of nested Node class -----------

  // instance variables of the SinglyLinkedList
  /** The head node of the list */
  private Node<E> head = null;               // head node of the list (or null if empty)

  private Node<E> currentNode = null; 
  
  private Node<E> previousNode = null; 
  /** Constructs an initially empty list. */
  public SinglyLinkedList() { }              // constructs an initially empty list


  /**
  *Adds an element based on the time that is already in a String (HHMMSS) format
  * @param text The message that needs to be added somewhere in the singlylinkedlist
  */ 
  public void add(final E text) {
    final int time = Integer.parseInt(text.toString().substring(0, 6));
    currentNode = head;
    previousNode = head;
    boolean found = false;
    // Checks if the list only has 1 element in it and determines if it should go before or after that element
    if (currentNode == null) {
      found = true;
      head = new Node<>(text, head);
    } else if (currentNode.next == null){
      found = true;
      int currentTime = Integer.parseInt(currentNode.getElement().toString().
      substring(0, 6));
      if (currentTime < time) {
        currentNode.next = new Node<>(text, null);
      } else {
        head = new Node<>(text, head);
      }
    }
    // A loop to find if the new element needs to go between 2 different elements
    while (!found && currentNode.next != null){
      int currentTime = Integer.parseInt(currentNode.getElement().toString().
      substring(0, 6));
      if (time < currentTime) { 
        found = true;
        if (previousNode == head) {
          int prevTime = Integer.parseInt(previousNode.getElement().toString().
      substring(0, 6));
          if (time < prevTime){
            head = new Node<>(text, head);
          } else {
            previousNode.next = new Node<>(text, currentNode);
          }   
        } else {
          previousNode.next = new Node<>(text, currentNode);
        }
      } else { 
        previousNode = currentNode;
        currentNode = currentNode.next;
      }
    }
    // If the element has still not been added, it adds the new element to the end of the list
    if (!found){
      currentNode.next = new Node<>(text, null);
    }
  }

  /**
  * Deletes a node inn the list by scanning the times in HHMMSS format
  * If the time searched for is not in the list then this method does nothing
  * @param text The full message that has the time which will get taken out in order to search
  */
  public void delete(E text){
    final int time = Integer.parseInt(text.toString().substring(0, 6));
    currentNode = head;
    previousNode = head;
    boolean found = false;
    // Searches the list to see if the times of the searched element and any in the list are the same
    while (!found && currentNode != null){
      int currentTime = Integer.parseInt(currentNode.getElement().toString().substring(0, 6));
      if (time == currentTime) { 
        found = true;
        // delete the last node
        if (currentNode.next == null){
          previousNode.next = null;
        } else if (currentNode == head){
          head = currentNode.next;
        } else {
          previousNode.next = currentNode.next;
          currentNode.next = null;
        }
      } else {
        previousNode = currentNode;
        currentNode = currentNode.next;
      }
    }
    // If the time searched for is not present then this method does nothing
  }

  /** 
  *Prints the entire linked list  
  */
  public void printList(){
    currentNode = head;
    while (currentNode != null){
      System.out.println(currentNode.getElement().toString());
      currentNode = currentNode.next;
      
    }
  }
}
