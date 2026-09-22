class Solution {
    List<List<Integer>> l=new ArrayList<>();

    void Solve(int[] nums, int i,List<Integer> arr){
        if(i>=nums.length){
            l.add(new ArrayList<>(arr));
            return;
        }
        arr.add(nums[i]);
        Solve(nums, i+1, arr);
        arr.removeLast();
        Solve(nums, i+1, arr);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> arr=new ArrayList<>();
        Solve(nums,0,arr);
        return l;
    }
}