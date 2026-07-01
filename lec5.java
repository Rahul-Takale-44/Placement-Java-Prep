public class lec5 {
    public static void main(String[] args) {
        int a = 10;

        if ( a%2 == 0 && a%3 == 0) {
            System.out.println("The number is divisible by both 2 and 3");

        }
        else if (a%2 == 0) {
            System.out.println("The number is divisible by 2");
        }
        else if (a%3 == 0) {
            System.out.println("The number is divisible by 3");
        }
        else {
            System.out.println("The number is not divisible by either 2 or 3");
        }
    }
}
