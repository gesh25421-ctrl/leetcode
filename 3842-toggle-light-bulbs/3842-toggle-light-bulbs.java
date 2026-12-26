class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> res=new ArrayList<Integer>();
        HashMap<Integer,Integer> hash=new HashMap<Integer,Integer>();
        for(int i=0;i<bulbs.size();i++){
            hash.put(bulbs.get(i),hash.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int x: hash.keySet()){
            if(hash.get(x)%2!=0){
                res.add(x);
            }
        }
        Collections.sort(res);
        return res;
        
    }
}