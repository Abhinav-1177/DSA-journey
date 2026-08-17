class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> st=new Stack<>();
        int n=heights.length;

        int max=0;
        for(int i=0;i<n;i++){
            int start=i;
            while(!st.isEmpty() && heights[i]<st.peek()[0]){
                int[] curr = st.pop();

                int h = curr[0];
                int idx = curr[1];
                int area=h*(i-idx);
                max=Math.max(max,area);
                start=idx;
            }
            st.push(new int[]{heights[i],start});
        }
        while (!st.isEmpty()) {

            int[] curr = st.pop();

            int height = curr[0];
            int index = curr[1];

            int area = height * (heights.length - index);

            max = Math.max(max, area);
        }

        return max;
    }
}