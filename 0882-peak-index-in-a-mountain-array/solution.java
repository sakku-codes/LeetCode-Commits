class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while(start < end){
            
            
            if(arr[start + (end-start)/2]> arr[(start + (end-start)/2)+1]){
                end = start + (end-start)/2;
            }
            else{
                start = (start + (end-start)/2)+1;
            }
        
    }
    return start;
}
}
