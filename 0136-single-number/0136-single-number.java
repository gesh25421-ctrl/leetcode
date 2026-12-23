class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> hash=new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++){
            hash.put(nums[i],hash.getOrDefault(nums[i],0)+1);

        }
        for(int key:hash.keySet()){
            if(hash.get(key)==1){
                return key;
            }
        }
        return 0;
    }
}