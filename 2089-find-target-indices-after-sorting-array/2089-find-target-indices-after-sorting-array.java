class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> arr=new ArrayList<>();
        int n=nums.length;
        int sm=0;
        int tv=0;
        for(int i=0;i<n;i++){
            if(nums[i]<target){
                sm++;
            }
            else if(nums[i]==target){
                tv++;
            }
        }
        for(int i=0;i<tv;i++){
            arr.add(sm++);
        }
        return arr;
    }
}