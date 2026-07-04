class Solution {
    public int dfs(int n,List<List<Integer>> front,List<List<Integer>> back, boolean[] visited){
        visited[n]=true;
        int ans=0;
        for(int i: front.get(n)){
            if(!visited[i]){
                ans+=1;
                ans+=dfs(i,front,back,visited);
            }
        }
        for(int j: back.get(n)){
            if(!visited[j]){
                ans+=dfs(j,front,back,visited);
            }
        }
        return ans;

    }
    public int minReorder(int n, int[][] connections) {
        List<List<Integer>> front=new ArrayList<>(n);
        List<List<Integer>> back=new ArrayList<>(n);
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++){
            front.add(new ArrayList<>());
            back.add(new ArrayList<>());
        }
        for(int[] i:connections){
            int a=i[0];
            int b=i[1];
            front.get(a).add(b);
            back.get(b).add(a);
        }
        return dfs(0,front,back,visited);
        
    }
}