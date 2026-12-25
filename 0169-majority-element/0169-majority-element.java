class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);

        }
//now we wanna find majority element..means it has to be greater than n/2..so
        for(int key:map.keySet()){
            if(map.get(key)>nums.length / 2){
                return key;
            }
        }
        return -1;
        
    }
}