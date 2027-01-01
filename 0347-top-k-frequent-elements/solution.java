class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int j = 0;
        while(j<nums.length){
            map.put(nums[j],map.getOrDefault(nums[j],0) + 1);
            j++;
        }
        
        ArrayList<Integer>[] buckets = new ArrayList[nums.length + 1];

        for(int num : map.keySet()){
            int count = map.get(num);

            if(buckets[count] == null){
                buckets[count] = new ArrayList<>();
            }

            buckets[count].add(num);
        }

        int[] ans = new int[k];
        int index = 0;

        for(int i = buckets.length-1 ; i>=0 && index<k; i--){
            if(buckets[i] != null){
                for(int num : buckets[i]){
                    ans[index++] = num;

                    if(index == k){
                        return ans;
                    }
                }
            }
        }

        return ans;
    }
}
