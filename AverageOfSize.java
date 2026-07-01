import java.util.LinkedList;
import java.util.Queue;

public class AverageOfSize {

    int k;
    int sum;
    Queue<Integer> q;

    AverageOfSize(int k) {
        this.k = k;
        this.sum = 0;
        q = new LinkedList<>();
    }

    public double avg(int data) {
        q.offer(data);
        sum += data;

        if (q.size() > k) {
            sum -= q.poll();
        }

        return (double) sum / q.size();
    }

    public static void main(String[] args) {
        AverageOfSize a = new AverageOfSize(3);

        System.out.println(a.avg(10));
        System.out.println(a.avg(20));
        System.out.println(a.avg(30));
    }
}  