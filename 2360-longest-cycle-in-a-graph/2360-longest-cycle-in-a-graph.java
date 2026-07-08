class Solution {
    int maxLen=-1;
    public int dfs(int src,int[] edges,boolean[] visited, int [] cp,int count){
        count++;
        visited[src]=true;
        cp[src]=count;
        int i=edges[src];
        if(i!=-1){
            if(!visited[i]){
                dfs(i,edges,visited,cp,count);
            }
            else if(cp[i]!=0){
                int path=cp[src]-cp[i]+1;
                maxLen=Math.max(maxLen,path);
            }
        }
        cp[src]=0;
        return maxLen;
    }
    
    public int longestCycle(int[] edges) {
        int n=edges.length;
        boolean[] visited=new boolean[n];
        int[]  cp=new int[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i,edges,visited,cp,0);
            }
        }
        return maxLen;
    }
}