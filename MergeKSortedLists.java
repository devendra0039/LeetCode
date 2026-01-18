public class MergeKSortedLists {

    public InsertAtLastNode  mergeTwoLinkedList(InsertAtLastNode node, ListNode node2){
        InsertAtLastNode tempSortedLL = new InsertAtLastNode();
        ListNode node1 = node.head;
        while (node1 != null || node2 != null ){
            if(node1 == null){
                tempSortedLL.insertData(node2.data);
                node2=node2.next;
            }else if(node2 == null){
                tempSortedLL.insertData(node1.data);
                node1=node1.next;
            }else {
                if(node1.data>node2.data){
                    tempSortedLL.insertData(node2.data);
                    node2=node2.next;
                }else {
                    tempSortedLL.insertData(node1.data);
                    node1=node1.next;
                }
            }

        }
        return tempSortedLL ;
    }

    public ListNode mergeKLists(ListNode[] lists) {
        InsertAtLastNode mergedSortedLinkedList = new InsertAtLastNode();
        if(lists.length == 1){
            return lists[0];
        }
        int n = lists.length;
        for(int i=0; i<n;i++){
            mergedSortedLinkedList=this.mergeTwoLinkedList(mergedSortedLinkedList,lists[i]);
        }
        return mergedSortedLinkedList.head;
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

    public static void main(String[] args) {
        InsertAtLastNode node1 = new InsertAtLastNode();
        InsertAtLastNode node2 = new InsertAtLastNode();
        InsertAtLastNode node3 = new InsertAtLastNode();
        node1.insertData(1);
        node1.insertData(4);
        node1.insertData(5);
        node2.insertData(1);
        node2.insertData(3);
        node2.insertData(4);
        node3.insertData(2);
        node3.insertData(6);
        ListNode[] data = {node1.head,node2.head,node3.head};
        MergeKSortedLists sol = new MergeKSortedLists();

        sol.display(sol.mergeKLists(data));
    }
}
