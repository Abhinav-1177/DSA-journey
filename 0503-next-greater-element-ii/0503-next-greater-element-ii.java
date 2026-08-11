class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            int e=i;
            int j=i+1;
            j=(j%n);
            while(j!=e){
                if(nums[e]<nums[j]){
                    arr[i]=nums[j];
                    break;
                }
                j++;
                j=(j%n);
            }
            if(j==e){
                arr[i]=-1;
            }
            
        }
        return arr;
    }
}