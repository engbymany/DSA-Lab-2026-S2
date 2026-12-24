package DoublyLinkedList;

public class DoublyLinkedList<E> {
    private Node<E> header;
    private Node<E> trailer;
    private int size=0;

    public DoublyLinkedList() {
        header=new Node(null,null,null);
        trailer=new Node(header,null,null);
        header.setNext(trailer);
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size()==0;

    }


private void addBetween(Node<E>p , E data, Node<E> n){
        Node<E> newNode=new Node(p,data,n);
        p.setNext(newNode);
        n.setPrev(newNode);
        size++;
}
public void addFirst(E data){
        addBetween(header,data,header.getNext());

}
public void addLast(E data){
        addBetween(trailer.getPrev(),data,trailer);

    }
public E getFirst(){
        return header.getNext().getData();
}
public E getLast(){
        return trailer.getPrev().getData();
    }
private E remove(Node<E> deletedNode){
        if (isEmpty())return null;
        E delete =deletedNode.getData();
        Node<E> p=deletedNode.getPrev();
        Node<E> n=deletedNode.getNext();
        p.setNext(n);
        n.setPrev(p);
        size--;
        return delete;
}
public E removeFirst(){
        return remove(header.getNext());
}
public E removeLast(){
        return remove(trailer.getPrev());
    }




    class Node<E>{
 private Node<E> prev;
 private E data;
 private Node<E> next;


    public Node(Node<E> prev, E data, Node<E> next) {
        this.prev = prev;
        this.data = data;
        this.next = next;
    }

    public Node<E> getPrev() {
        return prev;
    }

    public void setPrev(Node<E> prev) {
        this.prev = prev;
    }

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }

    public Node<E> getNext() {
        return next;
    }

    public void setNext(Node<E> next) {
        this.next = next;
    }
}

}
