class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        HashMap<String, String> m=new HashMap<>();
        for(List<String> str:knowledge){
            m.put(str.get(0),str.get(1));
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                i++;
                int l=i;
                while(i<s.length() && s.charAt(i)!=')' ){
                    i++;
                }
                String key=s.substring(l,i);
                sb.append(m.getOrDefault(key,"?"));
            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}