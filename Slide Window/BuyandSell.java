
public class BuyandSell {
    
    public static int BuyAndSell(int[] prices){
        int n = prices.length;
        int maxProfit = 0;
        int currnetProfit = 0;
        for(int i =0; i<n; i++){
            for(int j = i+1; j<n; j++){
              if(prices[j]>prices[i]){
                currnetProfit = prices[j] - prices[i];
                maxProfit = Math.max(maxProfit, currnetProfit);
              }
              else{
                currnetProfit = 0;
              }
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
   int[] prices = {7, 1, 5, 3, 6, 4};
   int maxProfit = BuyAndSell(prices);
   System.out.println("Maximum profit: " + maxProfit); 

    }
}
