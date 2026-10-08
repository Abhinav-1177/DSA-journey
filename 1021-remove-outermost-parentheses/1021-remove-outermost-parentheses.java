class Solution {
    
    public String removeOuterParentheses(String s) {
        int i=0;
        int op=0;
        StringBuilder sb=new StringBuilder();
        for(char ch :s.toCharArray()){
            if(ch=='('){
                if(op!=0){
                    sb.append(ch);
                }
                op++;
            }else{
                op--;
                if(op!=0){
                    sb.append(ch);
                }
            }
        }

        return sb.toString();
        
    }
}