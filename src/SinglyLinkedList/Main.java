package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> mylist= new SinglyLinkedList<String>();
        mylist.addFirst("Eman");
        mylist.addFirst("Sara");
        mylist.addFirst("Alzahra");
        System.out.println(mylist.getFirst());
        System.out.println(mylist.size());




    }
}
