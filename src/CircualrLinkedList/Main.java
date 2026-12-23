package CircualrLinkedList;

public class Main {
    public static void main (String[]  args){
        CircualrLinkedList<Integer> clist= new CircualrLinkedList<Integer>();
        clist.addFirst(1);
        clist.addFirst(2);
        clist.addFirst(6);
        clist.addLast( 8);
        clist.addLast(3);
        clist.addLast(5);
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
        clist.display();
        clist.rotate();
        clist.display();

}
    }
