class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        HashMap<String, String> m=new HashMap<>();
        for(List<String> str:knowledge){
            m.put(str.get(0),str.get(1));
        }
        int j;
        String ans="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                j=i+1;
                String temp="";
                while(s.charAt(j)!=')'){
                    temp+=s.charAt(j);
                    j++;
                }
                ans+=m.getOrDefault(temp,"?");
                i=j;
            }else{
                ans+=s.charAt(i);
            }
        }
        return ans;
    }
}