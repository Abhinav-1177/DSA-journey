class Solution {
    List<List<Integer>> graph= new ArrayList<>();
    public boolean bfs(boolean[] visited,int source, int destination){
        if(source==destination)  return true;
        Queue<Integer> q=new LinkedList<>();
        q.offer(source);
        visited[source]=true;
        while(!q.isEmpty()){
            int u=q.poll();
            for(int neighbor :graph.get(u)){
                if(!visited[neighbor]){
                    if(neighbor==destination) return true;
                    visited[neighbor]=true;
                    q.offer(neighbor);
                }
            }
       }
       return  false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int[] i:edges){
            int u=i[0];
            int v=i[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        return bfs(visited,source,destination);
    }
}