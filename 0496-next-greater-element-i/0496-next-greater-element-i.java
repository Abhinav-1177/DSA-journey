class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> stack=new Stack<>();
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=nums2.length-1;i>=0;i--){
            if(stack.isEmpty()){
                m.put(nums2[i],-1);
                stack.push(nums2[i]);
            }
            else if(stack.peek() > nums2[i]){
                m.put(nums2[i],stack.peek());
                stack.push(nums2[i]);
            }
            else{
                while( !stack.isEmpty() && nums2[i]>stack.peek()){
                    stack.pop();
                }
                if(stack.isEmpty()){
                    m.put(nums2[i],-1);
                    stack.push(nums2[i]);
                }
                else{
                    m.put(nums2[i],stack.peek());
                    stack.push(nums2[i]);
                }
            }
        }
        int ans[]=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            if(m.containsKey(nums1[i])){
                ans[i]=m.get(nums1[i]);
            }
        }
        return ans;
    }
}