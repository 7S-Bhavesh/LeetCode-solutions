class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int n=s.length();
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        Arrays.sort(freq);
        int c=0;
        int ans=0;
        for(int i=25;i>=0;i--){
            if(freq[i]>0){
                c++;
            }
            if(c>k){
                ans+=freq[i];
            }
        }
        return ans;
    }
}