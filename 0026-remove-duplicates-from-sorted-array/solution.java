class Solution {
    public int removeDuplicates(int[] nums) {
        
        if(nums.length == 0){
            return 0;
        }
        else{
            int k = 1;
            int j = 0;
            
            for(int i = 0; i<nums.length ; i++){
                if(nums[i] != nums[j]){
                    j=i;
                    nums[k] = nums[j];
                    k++;
                }
            }
            
            return k;
        }
    }
}
