import java.util.LinkedList;
import java.util.Queue;

public class QueueProblems {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        q.add(10);  
        q.add(20);
        q.add(30);    // adds 10
        q.offer(40); // adds 20

        int k =3;
        int sum = 0;
        for(int i = 0; i< q.size(); i++){
            sum = sum+q.peek();

            if(q.size()> k){
                sum = sum-q.poll();
                q.poll();
            }
        }
        
    
    }
}
