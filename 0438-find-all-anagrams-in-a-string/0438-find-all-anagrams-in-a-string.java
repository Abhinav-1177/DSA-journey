class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        Map<Character,Integer> m=new HashMap<>();
        int k=p.length();
        for(int i=0;i<k;i++){
            char ch=p.charAt(i);
            m.put(ch , m.getOrDefault(ch,0) + 1);
        }

        int i=0,j=0,count=m.size();
        List<Integer> l=new ArrayList<>();

        while(j<s.length()){
            if(m.containsKey(s.charAt(j))){
                m.put(s.charAt(j) , m.get(s.charAt(j))-1);
                if(m.get(s.charAt(j))==0 ){
                    count--;
                }
            }
            if(j-i+1<k) j++;

            else if(j-i+1==k){
                if(count==0){
                    l.add(i);
                }
                char ch=s.charAt(i);
                if(m.containsKey(ch)){
                    m.put(ch, m.get(ch)+1);
                    if(m.get(ch)==1){
                        count++;
                    }
                }
                i++;
                j++;
            }

        }
        return l;
    }
}