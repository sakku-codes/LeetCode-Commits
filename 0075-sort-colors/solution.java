class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        for(int i=n/2-1; i>=0; i--){
            heapify(nums,n,i);
        }
        for(int i=n-1; i>=0; i--){
            int temp = nums[0];
            nums[0] = nums[i];
            nums[i] = temp;

            heapify(nums,i,0);
        }

        


    }

    public void heapify(int[] arr, int n, int i){

        while(true){
            int largest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if(left < n && arr[left] > arr[largest]){                  
                largest = left;
            }

            if(right < n && arr[right] > arr[largest]){
                largest = right;
            }

            if(largest == i){
                break;
            }

            int temp = arr[largest];
            arr[largest] = arr[i];
            arr[i] = temp;

            i = largest;


        }
        
    }
}
