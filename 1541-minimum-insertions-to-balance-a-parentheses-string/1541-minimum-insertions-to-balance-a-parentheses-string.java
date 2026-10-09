class Solution {
    public int minInsertions(String s) {
        int op=0;
        int res=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                op++;
            }
            else{
                if(op>0){
                    op--;
                }
                else{
                    res++;
                }
                if(i+1 != s.length() && s.charAt(i+1)==')'){
                    i++;
                }
                else{
                    res++;
                }

            }
        }
       
        
        return res+(op*2);
    }
}