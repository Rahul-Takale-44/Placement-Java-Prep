import java.util.Scanner;
public class prefixSumUsingBF {
    
    public static void main(String[] args) {
        int []nums = new int [6];

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array numbers");
        for(int i=0; i<6;i++){
            nums[i] = sc.nextInt();
        }

        int [] prefixSum = new int [6];
        int sum;
        for(int i=0; i<nums.length; i++){
            sum = 0;
            for(int j =0; j<= i; j++){
                sum += nums[j];
            }

            prefixSum[i] = sum;
        }

      System.out.println("Original Array:");
for(int i=0; i<nums.length; i++){
    System.out.print(nums[i] + " ");
}

System.out.println();

System.out.println("Prefix Sum Array:");
for(int i=0; i<prefixSum.length; i++){
    System.out.print(prefixSum[i] + " ");
}
    }
}
