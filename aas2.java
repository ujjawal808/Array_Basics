public class aas2{
    public static void stock(int arr[]){
        int buyprice=Integer.MAX_VALUE;
        int Maxprofit=0;
        for(int i=0;i<arr.length;i++){
            if(buyprice<arr[i]){
                int profit=arr[i]-buyprice;
                Maxprofit=Math.max(Maxprofit,profit);
            }
            else{
                buyprice=arr[i];
            }
        }
        System.out.println(Maxprofit);
    }
    public static void main(String args[]){
        int arr[]={7,1,5,3,6,4};
        stock(arr);
    }
}