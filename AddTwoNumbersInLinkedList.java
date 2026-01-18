class ATNLLSolution {
    public void display(ListNode node)
    {
        while(node!=null)
        {
            System.out.print(node.data + " ");
            node = node.next;
        }
        System.out.println("");
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = null;
        ListNode tail = null;
        int carryVal = 0;
        if(l1 == null && l2 != null){
            return l2;
        } else if (l2 == null && l1 != null) {
            return l1;
        }else {
            while (l1 != null || l2 != null){
                if(l2 != null && l1 != null){
                    int sum = l2.data+l1.data+carryVal;
                    int insertVal = 0;
                    if(sum>9){
                        carryVal = sum/10;
                        insertVal = sum%10;
                    }else {
                        insertVal = sum;
                        carryVal=0;
                    }
                    ListNode newNode = new ListNode(insertVal);
                    if(head == null){
                        head=tail=newNode;
                    }else {
                        tail.next=newNode;
                        tail=tail.next;
                    }
                    l1=l1.next;
                    l2=l2.next;
                } else if (l1 == null) {
                    if(carryVal != 0){
                        int sum = l2.data+carryVal;
                        int insertVal = 0;
                        if(sum>9){
                            carryVal = sum/10;
                            insertVal = sum%10;
                        }else {
                            insertVal = sum;
                        }
                        ListNode newNode = new ListNode(insertVal);
                        if(head == null){
                            head=tail=newNode;
                        }else {
                            tail.next=newNode;
                            tail=tail.next;
                        }
                    }else {
                        ListNode newNode = new ListNode(l2.data);
                        if(head == null){
                            head=tail=newNode;
                        }else {
                            tail.next=newNode;
                            tail=tail.next;
                        }
                    }
                    l2=l2.next;
                }else {
                    if(carryVal != 0){
                        int sum = l1.data+carryVal;
                        int insertVal = 0;
                        if(sum>9){
                            carryVal = sum/10;
                            insertVal = sum%10;
                        }else {
                            insertVal = sum;
                        }
                        ListNode newNode = new ListNode(insertVal);
                        if(head == null){
                            head=tail=newNode;
                        }else {
                            tail.next=newNode;
                            tail=tail.next;
                        }
                    }else {
                        ListNode newNode = new ListNode(l1.data);
                        if(head == null){
                            head=tail=newNode;
                        }else {
                            tail.next=newNode;
                            tail=tail.next;
                        }
                    }
                    l1=l1.next;
                }
            }
            if (carryVal != 0){
                ListNode newNode = new ListNode(carryVal);
                if(head == null){
                    head=newNode;
                }else {
                    tail.next=newNode;
                }
            }
        }
        return head;
    }
}
public class AddTwoNumbersInLinkedList {
    public static void main(String[] args) {
        InsertAtLastNode list1 = new InsertAtLastNode();
        InsertAtLastNode list2 = new InsertAtLastNode();
        ATNLLSolution sol = new ATNLLSolution();
        list1.insertData(0);
//        list1.insertData(4);
//        list1.insertData(3);
        list2.insertData(7);
        list2.insertData(3);
//        list2.insertData(4);
        sol.display(sol.addTwoNumbers(list1.head,list2.head));
    }
}
