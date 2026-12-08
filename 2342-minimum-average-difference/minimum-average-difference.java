// class Solution {
//     public int minimumAverageDifference(int[] nums) {
//         int minAvg = Integer.MAX_VALUE;
//         int minIdx = 0;
//         for (int i=0;i<nums.length;i++){
//             int a1 = firstHalf(nums,i);
//             int a2 = secondHalf(nums,i);
//             int ans = Math.abs(a1 - a2);
//             if (ans < minAvg){
//                 minAvg = ans;
//                 minIdx = i;
//             }
//         }
//         return minIdx;
//     }

//     public int firstHalf (int[] nums, int i){
//         long sum = 0;
//         for (int j=0;j<=i;j++){
//             sum = sum + nums[j];
//         }
//         int average = (int)(sum / (i+1));
//         return average;
//     }

//     public int secondHalf (int[] nums, int i){
//         int n = nums.length;
//         long sum2 = 0;

//         if (i == n-1){
//             return 0;
//         }
//         for (int j=i+1;j<n;j++){
//             sum2 = sum2 + nums[j];
//         }
//         int average2 = (int)(sum2 / (n-i-1));
//         return average2;

//     }
// }






class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minAvg = Long.MAX_VALUE;
        int minIdx = 0;

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];

            long rightSum = totalSum - leftSum;

            long a1 = firstHalf(leftSum, i);
            long a2 = secondHalf(rightSum, i, nums.length);

            long ans = Math.abs(a1 - a2);

            if (ans < minAvg) {
                minAvg = ans;
                minIdx = i;
            }
        }

        return minIdx;
    }

    public long firstHalf(long sum, int i) {
        return sum / (i + 1);
    }

    public long secondHalf(long sum, int i, int n) {
        if (i == n - 1) {
            return 0;
        }

        return sum / (n - i - 1);
    }
}
