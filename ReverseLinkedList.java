class ListNode{
    int data;
    ListNode next;
    ListNode(int d){
        data=d;
        next=null;
    }
}

class RLLSolution {
    ListNode newHead;

    public ListNode reverseList(ListNode head) {
        while (head != null){
            ListNode newNode = new ListNode(head.data);
            newNode.next = newHead;
            newHead = newNode;
            head = head.next;
        }
        return newHead;
    }
}

public class ReverseLinkedList {
    ListNode head;
    public ListNode insert(int data) {
        ListNode node = new ListNode(data);
        node.next = head;
        head = node;
        return head;
    }
    public void display(ListNode list) {
        while (list != null) {
            System.out.print(list.data + " ");
            list = list.next;
        }
        System.out.println("");
    }

    public static void main(String[] args) {
        ListNode head;
        ReverseLinkedList RLL = new ReverseLinkedList();
        RLLSolution sol = new RLLSolution();
        RLL.insert(1);
        RLL.insert(2);
        RLL.insert(3);
        head = RLL.insert(4);
        RLL.display(head);
        head = sol.reverseList(head);
        RLL.display(head);
    }
}
