class Solution {
    public int maxProfit(int[] prices) {
        int minBuy = prices[0];
        int maxSell = prices[0];
        int profit = 0;
        for(int i = 0; i < prices.length-1; i++){
            int next = prices[i+1];
            if(minBuy > next){
                minBuy = next;
                maxSell = 0;
            }else if(maxSell < next){
                maxSell = next;
            } 
         
            if( maxSell - minBuy > profit){
             profit = maxSell - minBuy;
              System.out.println(profit);
            }
           
        } 
            
        return profit ;
    }
}
