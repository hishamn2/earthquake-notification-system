

/**
 * A basic doubly linked list implementation.
 * Modified to handle specific earthquake and watcher logic.
 *
 * @author Michael T. Goodrich
 * @author Roberto Tamassia
 * @author Michael H. Goldwasser
 */
public class DoublyLinkedList<E> {

  //---------------- nested Node class ----------------
  /**
   * Node of a doubly linked list.
   * Stores the element and pointers to next/prev nodes.
   */
  private static class Node<E> {
    private E element;            // reference to the element stored at this node
    private Node<E> prev;         // reference to the previous node 
    private Node<E> next;         // reference to the subsequent node

    public Node(E e, Node<E> p, Node<E> n) {
      element = e;
      prev = p;
      next = n;
    }

    public E getElement() { return element; }
    public Node<E> getPrev() { return prev; }
    public Node<E> getNext() { return next; }
    public void setPrev(Node<E> p) { prev = p; }
    public void setNext(Node<E> n) { next = n; }
  } 

  // instance variables of the DoublyLinkedList
  private Node<E> header;                    // header sentinel
  private Node<E> trailer;                   // trailer sentinel
  private int size = 0;                      // number of elements in the list

  /** Constructs a new empty list. */
  public DoublyLinkedList() {
    header = new Node<>(null, null, null);      // create header
    trailer = new Node<>(null, header, null);   // trailer is preceded by header
    header.setNext(trailer);                    // header is followed by trailer
  }

  // public accessor methods
  public int size() { return size; }
  public boolean isEmpty() { return size == 0; }

  // Returns the first real element
  public E first() {
    if (isEmpty()) return null;
    return header.getNext().getElement();
  }

  // Returns the last real element
  public E last() {
    if (isEmpty()) return null;
    return trailer.getPrev().getElement();
  }

  // public update methods
  // adds element to the begining of the list [TYPO 3]
  public void addFirst(E e) {
    addBetween(e, header, header.getNext());
  }

  // adds element to the end of the list
  public void addLast(E e) {
    addBetween(e, trailer.getPrev(), trailer);
  }

  // removes the first element
  public E removeFirst() {
    if (isEmpty()) return null;
    return remove(header.getNext());
  }

  // removes the last element
  public E removeLast() {
    if (isEmpty()) return null;
    return remove(trailer.getPrev());
  }

  // private helper to add between two nodes
  private void addBetween(E e, Node<E> predecessor, Node<E> successor) {
    Node<E> newest = new Node<>(e, predecessor, successor);
    predecessor.setNext(newest);
    successor.setPrev(newest);
    size++;
  }

  // private helper to remove a specific node
  private E remove(Node<E> node) {
    Node<E> predecessor = node.getPrev();
    Node<E> successor = node.getNext();
    predecessor.setNext(successor);
    successor.setPrev(predecessor);
    size--;
    return node.getElement();
  }

  // for debugging: prints the list
  public String toString() {
    StringBuilder sb = new StringBuilder("(");
    Node<E> walk = header.getNext();
    while (walk != trailer) {
      sb.append(walk.getElement());
      walk = walk.getNext();
      if (walk != trailer)
        sb.append(", ");
    }
    sb.append(")");
    return sb.toString();
  }

  // updates value at a specific index
  public void updateAtPosition(int position, E newValue){
      if(position < 0 || position >= size){
          throw new IndexOutOfBoundsException("invalid position" + position);
      }
      Node<E> current = header.getNext();
      // loop to find the node
      for(int i = 0; i <= position - 1; i++){
          current = current.getNext();
      }
      current.element = newValue;
  }

  /**
   * Special function to find and remove a watcher by name.
   * It traverses the list looking for a match.
   */
  public void deleteWatcher(String nameToRemove){
      Node<E> current = header.getNext();
      
      // loop through the whole list
      while(current != trailer){
           E data = current.getElement();
           
           // safety check to make sure it's a watcher object
           if(data instanceof watcher){
                watcher w = (watcher) data;
                
                // if names match, remove it
                if(w.getName().equals(nameToRemove)){
                    remove(current);
                    System.out.println(nameToRemove + " was removed from watch-list");
                    return; // exit after deleting
                }
           }
           current = current.getNext();
      } 
  }

 
   // Loops through the list to find the earthquake with the highest magnitude.
   
  // UPDATE: Now accepts currentTime to clean up old records before printing
  public void printLargestEq(double currentTime){
      
      // 1. CLEANUP: Remove earthquakes older than 6 hours relative to THIS query time
      // We have to check if the first element is actually an earthquake before casting
      while(!isEmpty()){
          E headData = first();
          if (headData instanceof earthquake) {
              earthquake oldest = (earthquake) headData;
              if (currentTime - oldest.getTime() > 6) {
                  removeFirst();
              } else {
                  break; // Oldest is valid, so everything else is valid
              }
          } else {
              break; // Should not happen if list contains earthquakes
          }
      }

      // 2. CHECK EMPTY: Now check if list is empty after cleanup
      if(isEmpty()){
          // FIXED: Changed message to match your expected output
          System.out.println("No record on list");
          return;
      }

      Double Max = -1.0;
      earthquake largest = null;
      Node<E> current = header.getNext();
      
      while(current != trailer){
         E data = current.getElement();
         if(data instanceof earthquake){
             earthquake d = (earthquake) data;
             if(d.getMagnitude() > Max){
                 Max = d.getMagnitude();
                 largest = d;
             }
         }
         current = current.getNext();
      }
      
      if (largest != null){
          System.out.println("Largest earthquake in the past 6 hours:");
          System.out.println("Magnitude " + largest.getMagnitude() + " at " + largest.getPlace());
      }
  }
  /**
   * Checks a specific earthquake against all watchers in the list.
   * If the watcher is close enough (based on magnitude), notify them.
   */
  public void findCloseWatchers(earthquake eq) {
        Node<E> curr = header.getNext();
        
        while (curr != trailer) {
            E temp = curr.getElement();
            if (temp instanceof watcher) {
                watcher w = (watcher) temp;
                
                // calculate distance
                double d = eq.distanceTo(w.getLatitude(), w.getLongitude());
                
                // The limit formula given in the assignment
                double limit = 2 * Math.pow(eq.getMagnitude(), 3);
                
                // if distance is within the limit, print message
                if (d < limit) {
                    System.out.println("Earthquake " + eq.getPlace() + " is close to " + w.getName());
                }
            }
            curr = curr.getNext();
        }
    }
}