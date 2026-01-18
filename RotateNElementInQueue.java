import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class RotateNElementInQueue {

    public Queue<Integer> rotateQueuq(Queue<Integer> q, int k){
        int count = 0;
        Stack<Integer> temp = new Stack<>();
        Stack<Integer> reverseTemp = new Stack<>();
        while (count<k){
            temp.push(q.peek());
            q.remove();
            count++;
        }
        while (!temp.empty()){
            reverseTemp.push(temp.peek());
            temp.pop();
        }
        while (!reverseTemp.empty()){
            q.add(reverseTemp.peek());
            reverseTemp.pop();
        }
        return q;
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);
        int k=3;
        RotateNElementInQueue sol = new RotateNElementInQueue();
        System.out.println(sol.rotateQueuq(queue,k));
    }
}
