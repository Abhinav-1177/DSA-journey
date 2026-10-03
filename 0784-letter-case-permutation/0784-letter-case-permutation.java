class Solution {
    List<String> str=new ArrayList<>();
    void solve(String ip, String op){
        if(ip.length()==0){
            str.add(op);
            return;
        }
        char ch=ip.charAt(0);
        ip=ip.substring(1);
        if(Character.isLetter(ch)){
            solve(ip, op+Character.toLowerCase(ch));
            solve(ip, op+Character.toUpperCase(ch));
        }else{
            solve(ip, (op+ch) );
        }
    }
    public List<String> letterCasePermutation(String s) {
        solve(s,"");
        return str;
    }
}