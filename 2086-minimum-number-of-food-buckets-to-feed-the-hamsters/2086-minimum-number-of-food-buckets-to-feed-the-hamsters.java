class Solution {
    public int minimumBuckets(String hamsters) {
        int l=hamsters.length();
        int foodbuck=0;
        int i=0;
        while(i<l){
            if(hamsters.charAt(i)=='H'){
                if(i<l-1 && hamsters.charAt(i+1)=='.'){
                    foodbuck++;
                    i=i+3;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.'){
                    foodbuck++;
                    i=i+1;
                }
                else{
                    return -1;
                }
            }
            else{
                i=i+1;
            }
        }
        return foodbuck;
    }
}