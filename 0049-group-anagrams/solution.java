import java.util.*;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        String[] SortedStrs = new String[strs.length];
        for(int i=0; i<strs.length; i++){
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String str = new String(arr);

            map.computeIfAbsent(str,k -> new ArrayList<>()).add(strs[i]);

        }

        return new ArrayList<>(map.values());
    }
}
