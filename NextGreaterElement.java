import java.util.*;

public class NextGreaterElement {
    public static void main(String[] args) {

        int arr[] = {1, 1, 2, 2};

        ArrayList<Integer> al = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            al.add(-1);
        }

        Stack<Integer> stack = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {

            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            if (!stack.isEmpty()) {
                al.set(i, stack.peek());
            }

            stack.push(arr[i]);
        }

        System.out.println(al);
    }
}