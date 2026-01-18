import java.util.ArrayList;

class RLSolution {
    public void display(ListNode node)
    {
        while(node!=null)
        {
            System.out.print(node.data + " ");
            node = node.next;
        }
        System.out.println("");
    }
    public void reorderList(ListNode head) {
        ArrayList<Integer> tempList = new ArrayList<>();
        ListNode tail = null;
        while (head != null){
            tempList.add(head.data);
            head=head.next;
        }
        int i=0;
        int j=tempList.size()-1;
        while (i<=j){
            if(head==null){
                head=tail=new ListNode(tempList.get(i));
                tail.next=new ListNode(tempList.get(j));
                tail=tail.next;
            }else {
                tail.next=new ListNode(tempList.get(i));
                tail=tail.next;
                if(i!=j){
                    tail.next=new ListNode(tempList.get(j));
                    tail=tail.next;
                }
            }
            i++;
            j--;
        }
        System.out.println(tempList);
    }
}
public class ReorderLinkedList {
    public static void main(String[] args) {
        InsertAtLastNode node = new InsertAtLastNode();
        node.insertData(1);
        node.insertData(2);
        node.insertData(3);
        node.insertData(4);
        node.insertData(5);
        RLSolution sol = new RLSolution();
        ListNode list = node.head;
        sol.reorderList(list);
        sol.display(list);
    }
}
