class Solution {
    public int[] productExceptSelf(int[] nums) {
        int zero =0;
        int product = 1;
        int[] result = new int[nums.length];
        for(int i=0; i< nums.length;i++){
            if(nums[i] == 0){
                zero++;
                continue;
            }
            product *= nums[i];

        }

        for(int i=0;i< nums.length;i++){
            if(zero >= 2){
                return result;
            }

            if(zero == 1){
                if(nums[i] == 0){
                    result[i] = product;
                } 

            }
            else{
                result[i] = product/nums[i];
                
            }
        }

        return result;

    }
}  
