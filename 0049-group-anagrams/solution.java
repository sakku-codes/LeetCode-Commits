class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i=0; i<strs.length ;i++){
        char[] chars = strs[i].toCharArray();
        Arrays.sort(chars);
        String Key = new String(chars);
        if(!map.containsKey(Key)){
            map.put(Key , new ArrayList<>());
            map.get(Key).add(strs[i]);
        }
        else{
            map.get(Key).add(strs[i]);
        }
        }
        return new ArrayList<>(map.values());
    }
 }
