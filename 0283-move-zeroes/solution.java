class Solution {
    public void moveZeroes(int[] nums) {
        for(int k = 0; k < nums.length-1; k++){
            int i = k;
            int j = k;
            while(j < nums.length){
            if(i==j){
                if(nums[i] == 0){
                    j++;
                }
                else{
                    i++;
                    j++;
                }
            }
            else{
                if(nums[j] == 0){
                    j++;
                }
                else{
                    nums[i] = nums[j];
                    nums[j] = 0;
                    i=j;
                }
            }
        }
        }

        
    }
}
