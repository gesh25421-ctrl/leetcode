class Solution {
    public int findCenter(int[][] edges) {
        HashSet<Integer> hash=new HashSet<Integer>();
        for(int i=0;i<edges.length;i++){
            if(hash.contains(edges[i][0]))
             return edges[i][0];
            else 
            hash.add(edges[i][0]);
            if(hash.contains(edges[i][1]))
             return edges[i][1];
            else
            hash.add(edges[i][1]);
            
        }
        return 0;
    }
}