class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] arr=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            int ele=0;
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    ele=j;
                    break;
                }
            }
            for(int j=ele+1;j<nums2.length;j++){
                if(nums2[ele]<=nums2[j]){
                    arr[i]=nums2[j];
                    break;
                }
            }
            if(arr[i]==0){
                arr[i]=-1;
            }
        }
        return arr;
    }
}