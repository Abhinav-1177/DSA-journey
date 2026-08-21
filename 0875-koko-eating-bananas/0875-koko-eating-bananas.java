class Solution {
   
    public int minEatingSpeed(int[] piles, int h) {
        int maxS=0;
        int minS=1;
        for(int i:piles){
            maxS=Math.max(maxS,i);
        }
        while(minS<maxS){
            int mid=(minS+maxS)/2;

            int hr=0;
            for(int i:piles){
                hr=hr + (int) Math.ceil((double) i/mid);
            }

            if(hr<=h){
                maxS=mid;
            }
            else{
                minS=mid+1;
            }
        }
        return maxS;


    }
}