import java.util.*;

class MedianFinder {

    PriorityQueue<Integer> small; // Max Heap
    PriorityQueue<Integer> large; // Min Heap

    public MedianFinder() {
        small = new PriorityQueue<>(Collections.reverseOrder());
        large = new PriorityQueue<>();
    }

    public void addNum(int num) {

        // Step 1: Add to max heap
        small.offer(num);

        // Step 2: Move largest from small to large
        large.offer(small.poll());

        // Step 3: Balance sizes
        if (large.size() > small.size() + 1) {
            small.offer(large.poll());
        }
    }

    public double findMedian() {

        if (large.size() > small.size()) {
            return large.peek();
        }

        return (large.peek() + small.peek()) / 2.0;
    }
}  