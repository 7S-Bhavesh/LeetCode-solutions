class Solution {
    public String resultingString(String s) {
     Stack<Character> st=new Stack<>();
     StringBuilder  ans=new StringBuilder();
     int n=s.length();
     for(int i=0;i<n;i++){
        if(st.isEmpty()){
            st.push(s.charAt(i));
            continue;
        }
        int diff=Math.abs(s.charAt(i)-st.peek());
        if(diff==1 || diff==25){
            st.pop();
            continue;
        }
        st.push(s.charAt(i));
     }   
     while(!st.isEmpty()){
        ans.append(st.pop());
     }
     ans.reverse();
     return ans.toString();
    }
}