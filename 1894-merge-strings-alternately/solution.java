class Solution {
    public String mergeAlternately(String word1, String word2) {
        
        StringBuilder sc = new StringBuilder();

        int left1 = 0;
        int left2 = 0;


        while(left1<word1.length() && left2<word2.length()){
            sc.append(word1.charAt(left1));
            sc.append(word2.charAt(left2));
            left1++;
            left2++;

        }
        if(word1.length()>word2.length()){
            sc.append(word1.substring(left1));
        }
        else{
            sc.append(word2.substring(left2));
        }
        return sc.toString();
    }
}
