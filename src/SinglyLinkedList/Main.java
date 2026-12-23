package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> mylist= new SinglyLinkedList<String>();
        mylist.addFirst("Eman");
        mylist.addFirst("Sara");
        mylist.addFirst("Alzahra");   //    e s n
        mylist.addlast("sajood");
        mylist.addlast("noor");
        mylist.removeFirst();
        mylist.removeFirst();
        mylist.removeLast();
        //System.out.println("item deleted :"+mylist.removeFirst());
        System.out.println(mylist.getFirst());
        System.out.println(mylist.getLast());

        mylist.display();
        //System.out.println(mylist.size());




    }
}
