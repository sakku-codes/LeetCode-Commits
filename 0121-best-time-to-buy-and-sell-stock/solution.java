class Solution {
    public int maxProfit(int[] cost) {
        int lowestPrice = cost[0];
        int profit = 0;
        int maxProfit = 0;
        for(int i=1; i<cost.length; i++){
            if(cost[i] < lowestPrice){
                lowestPrice = cost[i];
            }
            else{
                profit = cost[i] - lowestPrice;
                if(maxProfit < profit){
                maxProfit = profit;
                }
            }

            
        }
        return maxProfit;
        

        }
        
    }

