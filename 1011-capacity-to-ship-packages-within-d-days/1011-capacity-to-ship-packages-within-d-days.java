class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int minC=0, maxC=0;
        for(int i: weights){
            minC=Math.max(minC,i);
            maxC+=i;
        }
        while(minC<maxC){
            int mid=(minC+maxC)/2;
            int day=1;
            int sum=0;
            for(int j:weights){
                if(sum +j>mid){
                    sum=0;
                    day++;
                }
                sum+=j;
            }
            if(day>days){
                minC=mid+1;
            }
            else{
                maxC=mid;
            }
        }
        return maxC;
    }
}