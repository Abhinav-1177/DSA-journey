class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer,Integer> m=new HashMap<>();
        int i=0,j=0,max=0;
        while(j<fruits.length){
            m.put(fruits[j],m.getOrDefault(fruits[j],0)+1);

            while(m.size()>2){
                m.put(fruits[i],m.get(fruits[i])-1);
                if(m.get(fruits[i])==0){
                    m.remove(fruits[i]);
                    }
                i++;
            }

                max=Math.max(max,j-i+1);
                j++;
            
            
        }
        return max;
    }
}