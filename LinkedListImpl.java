class Node {
    int data;
    Node next;
    Node(int d)
    {
        data = d;
        next = null;
    }
}

public class LinkedListImpl {
    Node head;
    Node tail;
    public Node insertAtFirst(int data)
    {
        Node newNode = new Node(data);
        newNode.next = head;
        head  = newNode;
        return head;
    }

    public Node insertAtLast(int data){
        Node newNode = new Node(data);
        if(head==null){
            head=tail=newNode;

        }else {
            tail.next=newNode;
            tail=tail.next;
        }

        return head;
    }

    public Node insertAtLastWithoutTail(int data){
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return head;
        }else {
            Node iteratorHead = head;
            while (iteratorHead.next != null) {
                iteratorHead = iteratorHead.next;
            }
            iteratorHead.next = newNode;
            return head;
        }
    }


    public void display()
    {
        Node node = head;
        while(node!=null)
        {
            System.out.print(node.data + " ");
            node = node.next;
        }
        System.out.println("");
    }

    public void delete()
    {
        if (head == null){
            System.out.println("List is empty, not possible to delete");
            return;
        }
        System.out.println("Deleted: " + head.data);
        head = head.next;
    }
    public void deleteAtLast(){
        if (tail==null){
            System.out.println("List is empty, not possible to delete");
            return;
        }
        Node iteratorHead = head;
        while (iteratorHead != null){
            if (iteratorHead.next == tail){
                System.out.println("Deleted: "+tail.data);
                tail=iteratorHead;
                iteratorHead.next=null;
            }
            iteratorHead=iteratorHead.next;
        }

    }
    public static void main(String[] args) {
        LinkedListImpl ll = new LinkedListImpl();
        ll.insertAtLast(6);
        ll.insertAtLast(5);
//        ll.insertAtFirst(4);
//        ll.insertAtFirst(3);
//        ll.insertAtFirst(2);
//        ll.insertAtFirst(1);
        ll.insertAtLast(20);
//        ll.display();
//        ll.delete();
//        ll.deleteAtLast();
//        ll.delete();
//        ll.display();
//        ll.insertAtLastWithoutTail(1);
//        ll.insertAtLastWithoutTail(2);
//        ll.insertAtLastWithoutTail(3);
//        ll.insertAtLastWithoutTail(4);
        ll.display();
    }
}
