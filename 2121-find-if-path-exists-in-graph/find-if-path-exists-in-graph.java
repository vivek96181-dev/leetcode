class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int[] visited=new int[n];
        List<List<Integer>> matrix=new ArrayList<>();
        for(int i=0;i<n;i++){
            matrix.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int x=edges[i][0];
            int y=edges[i][1];
            matrix.get(x).add(y);
            matrix.get(y).add(x);
        }
        return dfs(matrix,visited,source,destination);

    }
    public boolean dfs(List<List<Integer>> matrix,int[] visited,int i,int d){
        if(i==d) return true;
        visited[i]=1;
        
        for(int i1:matrix.get(i)){
            if(visited[i1]==0){
                if(dfs(matrix,visited,i1,d)) return true;
            }
        }
        
        
        return false;

    }
}