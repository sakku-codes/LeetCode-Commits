class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplet = new ArrayList<>();
        int left = -1;
        int right = -1;

        Arrays.sort(nums);
        for(int i=0; i < nums.length -2; i++){
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            left = i+1;
            right = nums.length-1;
            while(left<right){
                long sum = (long)(nums[left] + nums[right] + nums[i]);
                if(sum == 0){
                List<Integer> temp = new ArrayList<>(
                    Arrays.asList(nums[i],nums[left],nums[right])
                );
                triplet.add(temp);
                left++;
                right--;
                while (left < right && nums[left] == nums[left - 1]) {
                    left++;
                }
                while (left < right && nums[right+1] == nums[right]) {
                    right--;
                }
            }

            else if((nums[left] + nums[right]) > (0 - nums[i])){
                right--;
            }

            else{
                left++;
            }
        }
    }
       
        return triplet;
    }
}

