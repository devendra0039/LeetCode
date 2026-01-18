class InsertAtLastNode{
    ListNode head;
    ListNode tail;
    public ListNode insertData(int data){
        ListNode newNode = new ListNode(data);
        if(head == null){
            head=tail=newNode;
        }else {
            tail.next=newNode;
            tail=tail.next;
        }
        return head;
    }
}

class MTSLLSolution{
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head=null;
        ListNode tail=null;
        if(list1 != null && list2 != null){
            while (list1 != null || list2 != null){
                if(list1 != null && list2 == null){
                    ListNode q = new ListNode(list1.data);
                    if(head == null){
                        head=tail=q;
                    }else {
                        tail.next=q;
                        tail=tail.next;

                    }
                    list1=list1.next;
                } else if (list1 == null && list2 != null) {
                    ListNode q = new ListNode(list2.data);
                    if(head == null){
                        head=tail=q;
                    }else {
                        tail.next=q;
                        tail=tail.next;
                    }
                    list2=list2.next;
                }else {
                    if(list1.data>list2.data){
                        ListNode q = new ListNode(list2.data);
                        if(head == null){
                            head=tail=q;
                        }else {
                            tail.next=q;
                            tail=tail.next;
                        }
                        list2=list2.next;
                    }else {
                        ListNode q = new ListNode(list1.data);
                        if(head == null){
                            head=tail=q;
                        }else {
                            tail.next=q;
                            tail=tail.next;
                        }
                        list1=list1.next;
                    }
                }
            }
        } else if (list1 == null) {
            head=list2;
        } else {
            head = list1;
        }
        return head;
    }
    public void display(ListNode node)
    {
        while(node!=null)
        {
            System.out.print(node.data + " ");
            node = node.next;
        }
        System.out.println("");
    }

}
public class MergeTwoSortedLinkedList {
    public static void main(String[] args) {
        MTSLLSolution sol = new MTSLLSolution();
        InsertAtLastNode node1 = new InsertAtLastNode();
        InsertAtLastNode node2 = new InsertAtLastNode();
        node1.insertData(1);
        node1.insertData(2);
        node1.insertData(4);
        node2.insertData(1);
        node2.insertData(3);
        node2.insertData(4);
        ListNode list1 = node1.head;
        ListNode list2 = node2.head;
        ListNode finalList  =  sol.mergeTwoLists(list1,list2);
        sol.display(finalList);
    }
}
