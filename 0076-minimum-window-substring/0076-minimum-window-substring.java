class Solution {
    public String minWindow(String s, String t) {
        Map<Character,Integer> m=new HashMap<>();

        for(char c:t.toCharArray()){
            m.put(c , m.getOrDefault(c,0)+1);
        }

        int i=0,j=0,count=m.size(),min=Integer.MAX_VALUE;
        String ans="";

        while(j<s.length()){
            if(m.containsKey(s.charAt(j))){
                m.put(s.charAt(j),m.get(s.charAt(j))-1);
                if(m.get(s.charAt(j))==0){
                    count--;
                }
            }
            while(count==0){
                char ch=s.charAt(i);
                if(j-i+1<min){
                    min=j-i+1;
                    ans=s.substring(i,j+1);
                }
                if(m.containsKey(ch)){
                    m.put(ch,m.get(ch)+1);
                    if(m.get(ch)>0){
                        count++;
                    }
                }
                i++;
            }
            j++;

        }
        
        return ans;
    }
}