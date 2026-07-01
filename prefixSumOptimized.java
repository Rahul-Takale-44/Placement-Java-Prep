public class prefixSumOptimized {
    public static void main(String[] args) {
        int [] nums = new int[] {3,2,6,5,4,9};

        int [] prefixSum = new int [nums.length];

        prefixSum[0] = nums[0];
        for(int i=1; i<nums.length; i++){
            prefixSum[i]
 = prefixSum[i-1] +  nums[i];
        }
    }
    
}
