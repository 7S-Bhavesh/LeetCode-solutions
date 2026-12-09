class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        long min=Integer.MAX_VALUE;
        long lef=0;
        int ans=0;
        for(int i=0;i<n;i++){
            lef+=nums[i];
            long ri=total-lef;
            long av1=(long)lef/(i+1);
            long av2=0;
            if(ri!=0){
             av2=ri/(n-i-1);
            }
            long diff=(long)Math.abs(av1-av2);
            System.out.println(diff);
            if(diff<min){
                ans=i;
                min=Math.min(min,diff);
            }

        }
        return ans;
    }
}