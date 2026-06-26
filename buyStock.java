import java.util.*;
public class buyStock {
    public static int buyandsell(int n[]){
        int buyPrice=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<n.length;i++){//current price i.e selling price.
            if(buyPrice<n[i]){
                int profit=n[i]-buyPrice;//find profit.
                 // To find max profit
            maxProfit=Math.max(maxProfit,profit);
            }
            else{
                buyPrice=n[i];//to update buyPrice to current price .
            }
           
        }
        return maxProfit;
    }
    public static void main(String args[]){
        int n[]={7,1,5,3,6,4};
        System.out.println(buyandsell(n));
    }
    
}
