class Solution {
    public String largestNumber(int[] nums) {
        if(nums.length>=2){
            int j;
            for(int i=1;i<nums.length;i++){
                int k=i;
                j=k-1;
                while(j>=0){
                    String str1=String.valueOf(nums[k]);
                    String str2=String.valueOf(nums[j]);

                    if( (str1 + str2).compareTo(str2 + str1) > 0){
                        int temp=nums[k];
                        nums[k]=nums[j];
                        nums[j]=temp;
                        k=j;
                    }
                    j--;
                }
            }
        }
        if (nums[0] == 0) {
            return "0";
        }

        StringBuilder s = new StringBuilder();

        for (int e : nums) {
            s.append(e);
        }

        return s.toString();

    }
}