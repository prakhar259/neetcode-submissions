class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> result = new HashMap<>();
        int[] ans = new int[2];

        for(int i=0; i < nums.length;i++){
            int complement = target - nums[i];
            if(result.containsKey(complement)){
                return new int[]{result.get(complement), i};
            }
            else{
                result.put(nums[i], i);
            }
        }

        return new int[]{};
        
    }
}
