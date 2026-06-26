public class pq_3 {
    public static int calProfit(int num[]){
        int buyprice=num[0];
        int maxProfit=0;
        for(int i=0;i<num.length;i++){
            if(buyprice<num[i]){
                int profit=num[i]-buyprice;
                maxProfit=Math.max(maxProfit,profit);
            }
            else{
                buyprice=num[i];
            }
            

        }
        return maxProfit;
    }
    public static void main(String args[]){
        int num[]={7,1,5,3,6,4};
        System.out.println(calProfit(num));
    }
    
}
