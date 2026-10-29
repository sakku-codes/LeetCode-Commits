class Solution {
    public int pivotIndex(int[] nums) {
        HashMap<Integer,Integer> leftSum = new HashMap<>();
        HashMap<Integer,Integer> rightSum = new HashMap<>();
        rightSum.put(nums.length-1,0);
        leftSum.put(0,0);
        for(int i=1;i<nums.length;i++){
            leftSum.put(i,leftSum.getOrDefault(i-1,0)+nums[i-1]);
        }

        for(int i=nums.length-2;i>=0;i--){
            rightSum.put(i,rightSum.getOrDefault(i+1,0)+nums[i+1]);
        }

        for(int i=0; i<nums.length ; i++){
            if(leftSum.get(i).equals(rightSum.get(i))){
                return i;
            }
        }

        return -1;
    }
}
