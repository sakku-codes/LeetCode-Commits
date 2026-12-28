import java.util.*;
class Solution {
    public String longestCommonPrefix(String[] strs) {
        int[] alphabets = new int[26];
        int j = 0;
        int minWord = Integer.MAX_VALUE;
        StringBuilder st = new StringBuilder();
        for(int i=0; i<strs.length; i++){
            if(minWord > strs[i].length()){
                minWord = strs[i].length();
            }
        }
        while(j<minWord){
           for (int i=1; i<strs.length; i++){
                if(strs[0].charAt(j) != strs[i].charAt(j)){
                    return st.toString();
                }
                else{
                    continue;
                }
            }
            st.append(strs[0].charAt(j));
            j++; 
        }
        return st.toString();
    }
}
