public class circular_array {
    public static void main(String[] args) {
       int[] nums = {5, -3, 5};

        int total = 0;

        int maxSum = nums[0];
        int curMax = 0;

        int minSum = nums[0];
        int curMin = 0;

        for(int i=0;i<nums.length;i++){
            curMax=Math.max(nums[i], curMax+nums[i]);
            maxSum=Math.max(maxSum, curMax);
            curMin=Math.min(nums[i], curMin+nums[i]);
            minSum=Math.min(minSum, curMin);

            total+=nums[i];
        }

        if (maxSum < 0) {
            System.out.println(maxSum);
            return;
        }

        System.out.println(Math.max(maxSum, total - minSum));
    }
}
