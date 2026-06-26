public class stocks {
    public static void buyandsell(int prices[]){
        int buyprice=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<prices.length;i++){
            if(buyprice<prices[i]){
                int profit=prices[i]-buyprice;//todays profit[selling price -cost price]
                maxProfit=Math.max(maxProfit,profit);

            }
            else{
                buyprice=prices[i];//this stocks we have to buy now not purchase
            }
        }
        System.out.println(maxProfit);
    }
    public static void main(String args[]){
        int prices[]={7,1,5,3,6,4};
        buyandsell(prices);

    }
    
}
