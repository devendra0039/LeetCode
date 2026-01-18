class QNode{
     int  data;
     QNode next;
    public QNode(int data){
        this.data=data;
        this.next=null;
    }
}

class QueueOperations{
    private QNode front;
    private QNode rear;
    private int size=0;
    private int maxsize;
    public QueueOperations(int maxSize){
        this.maxsize=maxSize;
    }
    public QNode enqueue(int data){
        QNode newNode = new QNode(data);
        if(!isFull()){
            System.out.println("Adding "+data+" in the queue");
            if(front==null){
                front=rear=newNode;
            }else {
                rear.next=newNode;
                rear=rear.next;
            }
            size++;
        }else {
            System.out.println("Queque is full can't add "+data);
        }
        return front;
    }

    public QNode dequeue(){
        front=front.next;
        size--;
        return front;
    }

    public boolean isEmpty(){
        return size<=0?true:false;
    }
    public boolean isFull(){
        return size==maxsize?true:false;
    }
    public int getFront(){
        return front.data;
    }
    public int getRear(){
        return rear.data;
    }
    public void display(){
       QNode n = front;
       if(size==0)
           System.out.println("Queque is Empty");
        else{
            while (n!=null){
                System.out.print( n.data + " " );
                n=n.next;
            }
       }
    }
}
public class QuequeImpl {
    public static void main(String[] args) {
        QueueOperations op = new QueueOperations(5);
        op.display();
        op.enqueue(5);
        op.enqueue(6);
        op.enqueue(7);
        op.enqueue(8);
        op.enqueue(9);
        op.enqueue(10);
        System.out.println(op.getRear());
        System.out.println(op.getFront());
        op.display();
    }
}
