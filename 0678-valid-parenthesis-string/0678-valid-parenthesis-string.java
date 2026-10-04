class Solution {
    Boolean dp [][]=new Boolean[101][101];

    boolean checkValid(int i, int op, String s){
        boolean isValid=false;
        if(i==s.length() ){
            if(op==0){
                return true;
            }
            else{
                return isValid;
            }
        }
        if(dp[i][op]!=null){
            return dp[i][op];
        }
        if(s.charAt(i)=='('){
            isValid= isValid || checkValid(i+1,op+1,s);
        }
        else if(s.charAt(i)=='*'){
            isValid = isValid || checkValid(i+1,op+1,s);
            isValid = isValid || checkValid(i+1,op,s);
            if(op>0){
                isValid = isValid || checkValid(i+1,op-1,s);
            }
        }
        else{
            if(op>0){
                isValid = isValid || checkValid(i+1,op-1,s);
            }
        }
        return dp[i][op]=isValid;
    }
    public boolean checkValidString(String s) {
        return checkValid(0,0,s);
    }
}