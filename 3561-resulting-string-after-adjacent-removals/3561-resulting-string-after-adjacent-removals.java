class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
                continue;
            }
            char nextCh = (s.charAt(i)=='z')? 'a':(char) (s.charAt(i)+1);
            char prevCh = (s.charAt(i)=='a')? 'z':(char) (s.charAt(i)-1);
            if(nextCh == st.peek() || prevCh== st.peek()){
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
        }

        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();

    }
}