class Solution {
    public void reverseString(char[] s) {
        swap(s,0,s.length-1);
    }
    public void swap(char[] s,int i, int j){
       if(i>=j){
        return;
       }
       char c = s[i];
       s[i] = s[j];
       s[j] = c;

       swap(s,i+1,j-1);
    }
    
}
