class Solution {
    public int maxSum(List<Integer> nums, int k) {
        int[] arr = new int[32];
        long result = 0;
        int mod = 1_000_000_007;
        for (int num : nums) {
            for (int b = 0; b < 32; b++) {
                if ((num & (1 << b)) != 0) {
                    arr[b]++;
                }
            }
        }
        while (k > 0) {
            long curr = 0;

            for (int b = 0; b < 32; b++) {
                if (arr[b] > 0) {
                    arr[b]--;
                    curr |= (1L << b);
                }
            }

            result = (result + curr * curr) % mod;
            k--;
        }

        return (int) result;
    }
}