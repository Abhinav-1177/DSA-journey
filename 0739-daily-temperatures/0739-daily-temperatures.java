class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack=new Stack<>();
        // Map<Integer,Integer> m=new HashMap<>();
        int arr[]=new int[temperatures.length];
        for(int i=temperatures.length-1;i>=0;i--){
            if(stack.isEmpty()){
                // m.put(i,0);
                arr[i]=0;
                stack.push(i);
            }
            else if( temperatures[stack.peek()]>temperatures[i] ){
                // m.put(i,stack.peek()-i);
                arr[i]=stack.peek()-i;
                stack.push(i);
            }
            else{
                while(!stack.isEmpty() && temperatures[stack.peek()]<=temperatures[i]){
                    stack.pop();
                }
                if(stack.isEmpty()){
                    // m.put(i,0);
                    arr[i]=0;
                    stack.push(i);
                }
                else{
                    // m.put(i,stack.peek()-i);
                    arr[i]=stack.peek()-i;
                    stack.push(i);
                }
            }
        } 
         
        return arr;
    }
}