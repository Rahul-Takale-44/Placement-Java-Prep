import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {

        String str = "abbac";

        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {

            if (!stack.isEmpty() && stack.peek() == ch) {
                stack.pop(); 
            } else {
                stack.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : stack) {
            ans.append(ch);
        }

        System.out.println(ans);
    }
}