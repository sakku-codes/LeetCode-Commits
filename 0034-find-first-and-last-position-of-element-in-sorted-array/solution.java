class Solution {
    static int[] searchRange(int [] nums, int t){
        int[] ans = {-1,-1};
        ans[0] = search(nums, t, true);
        ans[1] = search(nums, t, false);
        
        return ans;
          
    }

    static int search(int[] nums, int t, boolean findFirstIndex){
        int start = 0;
        int end = nums.length - 1;
        int ans = -1;
        
        while(start <= end){
                
                int mid = start + (end-start)/2;
                if(nums[mid]<t){
                    start = mid+1;
                }
                else if(nums[mid] > t){
                    end = mid-1;
                }
                else{
                    ans = mid; // it's our potential answer
                    if(findFirstIndex){
                        end = mid-1;
                    }
                    else{
                        start = mid+1;
                    }
                }
                
                
            }
            

        return ans;
    
}
}
