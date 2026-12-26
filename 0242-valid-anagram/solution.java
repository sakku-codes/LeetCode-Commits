class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        char[] sarr = s.toCharArray();

        Arrays.sort(sarr);

        String sString = new String(sarr);

        char[] tarr = t.toCharArray();

        Arrays.sort(tarr);

        String tString = new String(tarr);

        return sString.equals(tString);
           
        

    }
}
