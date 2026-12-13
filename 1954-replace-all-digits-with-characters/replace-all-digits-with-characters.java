class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        int n=sb.length();
        for(int i=1;i<n;i+=2){
            int val=sb.charAt(i-1)+Integer.parseInt(sb.charAt(i)+ "");
          
              sb.setCharAt(i,(char)val);
            
        }
        return sb.toString();
    }
}