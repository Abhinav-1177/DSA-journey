class Solution {
    List<List<Integer>> graph=new ArrayList<>();

    public void dfs(int source, boolean[] visited){
        visited[source]=true;
        for(int neighbor : graph.get(source)){
            if(!visited[neighbor]){
                dfs(neighbor,visited);
            }
        }
    }
    public  void addEdges(int u, int v){
        graph.get(u).add(v);
        graph.get(v).add(u);
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean []visited=new boolean[n];
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            addEdges(edges[i][0],edges[i][1]);
        }
        dfs(source,visited);
        return visited[destination];
    }
}