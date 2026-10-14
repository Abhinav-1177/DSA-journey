class Solution {
    public String maxSumOfSquares(int num, int sum) {
        if(sum>9*num){
            return "";
        }
        int arr[]=new int[num];
        for(int i=0;i<num;i++){
            arr[i]=Math.min(9,sum);
            sum=sum-arr[i];
        }
        StringBuilder str = new StringBuilder();

        for (int digit : arr) {
            str.append(digit);
        }

        return str.toString();
    }
}