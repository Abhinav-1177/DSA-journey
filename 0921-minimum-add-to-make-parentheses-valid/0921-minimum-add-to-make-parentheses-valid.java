class Solution {
    public int minAddToMakeValid(String s) {
        int op=0;
        int cl=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                // stack.push(ch);
                cl++;
            }
            else if(ch==')' && cl!=0){
                // stack.pop();
                cl--;
            }
            else{
                op++;
            }
            
        }
        return op+cl;
    }
}