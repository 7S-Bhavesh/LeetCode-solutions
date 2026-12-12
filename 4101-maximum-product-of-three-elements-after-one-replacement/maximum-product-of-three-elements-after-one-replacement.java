class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long max1=Math.abs(1L*nums[n-1]*nums[n-2]*(long)Math.pow(10,5));
        long max2=Math.abs(1L*nums[0]*nums[1]*(long)Math.pow(10,5));
        long max3=Math.abs(1L*nums[0]*nums[n-1]*(long)Math.pow(10,5));

        return (long)Math.max(max1,Math.max(max2,max3));
    }
}