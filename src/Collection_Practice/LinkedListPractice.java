package Collection_Practice;
import java.util.LinkedList;

public class LinkedListPractice {
    public static void main(String[] args){
        LinkedList<Integer> linkedlist=new LinkedList<>();
        linkedlist.add(10);
        linkedlist.add(20);
        linkedlist.add(30);
        linkedlist.add(40);
        linkedlist.add(50);
        linkedlist.add(60);
        linkedlist.add(70);
        System.out.println(linkedlist);
        System.out.println("after removing first") ;
    linkedlist.removeFirst();
    System.out.println(linkedlist);
    System.out.println("After Removing last");
    linkedlist.removeLast();
    System.out.println(linkedlist);
    System.out.println("after adding first");
   linkedlist.addFirst(10);
   System.out.println(linkedlist);
    System.out.println("after adding last");
    linkedlist.addLast(70);
    System.out.println(linkedlist);
        System.out.println("First Element: " + linkedlist.getFirst());

        System.out.println("Last Element: " + linkedlist.getLast());

        System.out.println("Element at index 4: " + linkedlist.get(4));
    }
}
