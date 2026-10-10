class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int arr[]=new int[100001];
        
        int n=nums1.length;
        for(int i=0;i<n;i++){
            int d=(Math.abs(nums1[i]-nums2[i]));
            arr[d]++;
        }
        int k=k1+k2;
        for(int j=100000; j>0 && k>0; j--){
            int countOps = Math.min(arr[j], k);
            arr[j]-=countOps;
            arr[j-1]+=countOps;
            k-=countOps;
        }
        long res=0;
        for (int d = 1; d <= 100000; d++) {
            res += (long) arr[d] * d * d;
        }


        return res;

    }
}