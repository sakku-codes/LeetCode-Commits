class Solution {
    public int majorityElement(int[] nums) {
        // HashMap<Integer,Integer> map = new HashMap<>();
        // int maxKey = 0;
        // int n = nums.length;
        // for(int i : nums){
        //     int count = map.getOrDefault(i,0)+1;
        //     map.put(i,count);
        //     if(count > n/2){
        //         maxKey = i;
        //         break;
        //     }
        // }
        // return maxKey;
        
        // Boyer Moore Voting Algo

        int candidate = nums[0] ;
        int count = 0 ;

        for(int i : nums){
            if(count == 0){
                candidate = i;
                count = 1;
            }

            else{
                if(i == candidate){
                    count++;
                }
                else{
                    count--;
                }
            }

        }
        return candidate;
    }
}
