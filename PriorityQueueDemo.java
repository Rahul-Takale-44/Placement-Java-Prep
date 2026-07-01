import java.util.PriorityQueue;

public class PriorityQueueDemo {

    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Add elements
        pq.offer(10);
        pq.offer(20);
        pq.offer(30);
        pq.offer(5);

        System.out.println("Priority Queue: " + pq);

        // View smallest element
        System.out.println("Peek: " + pq.peek());

        // Remove smallest element
        System.out.println("Poll: " + pq.poll());

        System.out.println("After Poll: " + pq);

        // Remove specific element
        pq.remove(20);

        System.out.println("After Remove(20): " + pq);

        // Traverse
        System.out.println("Elements:");
        for (Integer num : pq) {
            System.out.println(num);
        }
    }
} 