class Solution {
    public void rotate(int[] nums, int k) {
        int l=nums.length;
        if (l == 0) return;

        k = k % l;
        for(int i=0;i<l/2;i++){
            int temp=nums[i];
            nums[i]=nums[l-i-1];
            nums[l-i-1]=temp;
        }
        for(int i=0;i<k/2;i++){
            int temp=nums[i];
            nums[i]=nums[k-i-1];
            nums[k-i-1]=temp;
        }
        int left = k;
int right = l - 1;

while (left < right) {
    int temp = nums[left];
    nums[left] = nums[right];
    nums[right] = temp;
    left++;
    right--;
}
    }
}