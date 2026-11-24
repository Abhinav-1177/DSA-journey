class Solution {
    int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    long lcm(long a, long b) {
        return (a / gcd((int)a, (int)b)) * b;
    }

    public int maxLength(int[] nums) {
        int n=nums.length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int g=0;
            long l = 1;
            long prod = 1;

            for (int j = i; j < n; j++) {

                g = gcd(g, nums[j]);
                l = lcm(l, nums[j]);
                prod *= nums[j];

                if (prod == l * g) {
                    max = Math.max(max, j - i + 1);
                }
            }
        }
        return max;
    }
}