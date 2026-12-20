class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0,minprice=prices[0];
        
       for(int i=0;i<prices.length;i++){
            if(prices[i]-minprice>maxprofit){
                maxprofit=prices[i]-minprice;
            }
            if(prices[i]<minprice){
                minprice=prices[i];
            }
       }
        return maxprofit;

    }
}