class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> hash=new HashMap<Integer,Integer>();

        int majority=0,res=0;
        for(int i=0;i<nums.length;i++){
            hash.put(nums[i],hash.getOrDefault(nums[i],0)+1);
            if(hash.get(nums[i])>majority){
                res=nums[i];
                majority=hash.get(nums[i]);
            }
        }
        return res;
        
    }
}