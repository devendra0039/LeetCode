 class LLCSolution {
    public boolean hasCycle(ListNode head) {
        if(head==null) return false;
        ListNode walker = head;
        ListNode runner = head;
        while(runner.next!=null && runner.next.next!=null) {
            walker = walker.next;
            runner = runner.next.next;
            if(walker==runner) return true;
        }
        return false;
    }
}
public class LinkedListCycle {
    public static void main(String[] args) {
//        InsertAtLastNode node = new InsertAtLastNode();
//        node.insertData(3,2,)
    }
}
