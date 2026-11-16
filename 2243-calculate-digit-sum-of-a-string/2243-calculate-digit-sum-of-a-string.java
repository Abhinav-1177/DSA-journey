class Solution {
    public String digitSum(String s, int k) {
        while(s.length()>k){
            int count=0;
            int n=s.length();
            int num=0;
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<n;i++){
                num += s.charAt(i) - '0';
                count++;

                if(count==k){
                    sb.append(num);
                    num=0;
                    count=0;
                }
                else if(i==n-1){
                    sb.append(num);
                }
            }
            s=sb.toString();
        }
        return s;
    }
}