class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> m=new HashMap<>();
       
        for(char i:text.toCharArray()){
            if(i=='b' || i=='a' || i=='l' || i=='o' || i=='n'){
                m.put(i,m.getOrDefault(i,0)+1);
            }
        }
        int x= Math.min( m.getOrDefault('b',0) ,( Math.min( m.getOrDefault('a',0) , m.getOrDefault('n',0))));
        int y=Math.min( m.getOrDefault('l',0) , m.getOrDefault('o',0));
        return Math.min(x,y/2);
    }
}