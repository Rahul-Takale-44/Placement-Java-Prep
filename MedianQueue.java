import java.util.LinkedList;
import java.util.Queue;

public class MedianQueue {

    Queue<Integer> q;

    MedianQueue() {
        q = new LinkedList<>();
    }

    public double median(int data) {
        q.offer(data);

        Queue<Integer> temp = new LinkedList<>(q);

        int n = temp.size();
        int mid = n / 2;

        if (n % 2 == 1) {
            for (int i = 0; i < mid; i++) {
                temp.poll();
            }
            return temp.peek();
        } else {
            for (int i = 0; i < mid - 1; i++) {
                temp.poll();
            }

            int first = temp.poll();
            int second = temp.peek();

            return (first + second) / 2.0;
        }
    }

    public static void main(String[] args) {
        MedianQueue m = new MedianQueue();

        System.out.println(m.median(10));
        System.out.println(m.median(20));
        System.out.println(m.median(30));
        System.out.println(m.median(40));
        System.out.println(m.median(50));
    }
}