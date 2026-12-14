class Solution {
    public int equalPairs(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        
        HashMap<List<Integer>,Integer> map=new HashMap<>();
        for(int[] i:grid){
            List<Integer> l=new ArrayList<>();
            for(int j:i){
                l.add(j);
            }
            map.put(l,map.getOrDefault(l,0)+1);
        }
        int ans=0;
        for(int j=0;j<n;j++){
            List<Integer> l=new ArrayList<>();
            for(int i=0;i<m;i++){
                l.add(grid[i][j]);
            }
            if(map.containsKey(l)){
                ans+=map.get(l);
            }
        }
        return ans;
    }
}