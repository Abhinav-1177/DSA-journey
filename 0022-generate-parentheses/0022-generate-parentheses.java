class Solution {
    List<String> l=new ArrayList<>();
    void solve(int n, int open, int close, String str){
        if(open==n && close==n){
            l.add(str);
            return;
        }
        if(open<n){
            str+="(";
            solve(n,open+1,close,str);
            str=str.substring(0,str.length()-1);
        }
        if(close<open){
            str+=")";
            solve(n,open,close+1,str);
            str=str.substring(0,str.length()-1);
        }

    }
    public List<String> generateParenthesis(int n) {
        String  str="";
        solve(n,0,0,str);
        return l;
    }
}