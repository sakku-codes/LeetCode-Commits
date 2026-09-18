class Solution {
    public boolean checkPalin(String s,int i,int j){
        if(i>=j){
            return true;
        }
        if(!(('a'<=s.charAt(i) && 'z'>=s.charAt(i)) || ('0'<=s.charAt(i) && '9'>=s.charAt(i)) || ('A'<=s.charAt(i) && 'Z'>=s.charAt(i)))) return checkPalin(s,i+1,j);
        
        if(!(('a'<=s.charAt(j) && 'z'>=s.charAt(j)) || ('0'<=s.charAt(j) && '9'>=s.charAt(j)) || ('A'<=s.charAt(j) && 'Z'>=s.charAt(j)))) return checkPalin(s,i,j-1);
        

        if(Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))){
            return false;
        }
        return checkPalin(s,i+1,j-1);
    }
    public boolean isPalindrome(String s) {
    
    boolean b = checkPalin(s,0,s.length()-1);
    return b;
    }
}
