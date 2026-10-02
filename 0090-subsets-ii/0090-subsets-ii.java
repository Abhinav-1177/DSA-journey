class Solution {
    List<List<Integer>> l=new ArrayList<>();

    void solve(int i, int[] nums, List<Integer> arr){
        l.add(new ArrayList<>(arr));

        for(int j = i; j < nums.length; j++) {

            if(j > i && nums[j] == nums[j - 1]) {
                continue;
            }

            arr.add(nums[j]);
            solve(j + 1, nums, arr);
            arr.remove(arr.size() - 1);
        }

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> arr=new ArrayList<>();
        solve(0,nums,arr);
        return l;
    }
}