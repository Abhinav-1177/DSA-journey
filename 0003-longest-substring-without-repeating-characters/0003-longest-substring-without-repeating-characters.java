class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> m=new HashMap<>();
        int i=0,j=0,max=Integer.MIN_VALUE;
        while(j<s.length()){
            char ch=s.charAt(j);
            m.put(ch , m.getOrDefault(ch,0)+1);
            if(m.get(ch)>1){
                while(m.get(ch)>1){
                    m.put(s.charAt(i),m.get(s.charAt(i))-1);
                    if(m.get(s.charAt(i))==0){
                        m.remove(s.charAt(i));
                    }
                    i++;
                }
                j++;
            }
            else{
                max=Math.max(max,j-i+1);
                j++;
            }
        }
        return max==Integer.MIN_VALUE?0:max;
    }
}