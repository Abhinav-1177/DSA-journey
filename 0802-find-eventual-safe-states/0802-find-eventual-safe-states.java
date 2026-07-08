class Solution {
    public boolean dfs(int src,int[][] graph,boolean[]  visited, boolean[] curr){
        visited[src]=true;
        curr[src]=true;
        for(int i: graph[src]){
            if(!visited[i]){
                if(dfs(i,graph,visited,curr)){
                    return true;
                }
            }
            else if(curr[i]){
                return true;
            }
        }
        curr[src]=false;
        return false;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        boolean[] visited=new boolean[graph.length];
        boolean[] curr=new boolean[graph.length];
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                dfs(i,graph,visited,curr);
            }
        }
        for(int i=0;i<graph.length;i++){
            if(!curr[i]){
                l.add(i);
            }
        }
        return l;
        
    }
}