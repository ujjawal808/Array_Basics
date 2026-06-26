public class prefixMax {
    // TO make a function of arr
    public static void sumprefix(int arr[]){
        int maxSum=Integer.MIN_VALUE;
        int currsum=0;
        // to make a new prefix arr 
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                currsum=(i==0) ? prefix[j]:prefix[j]-prefix[i-1];
                if(currsum>maxSum){
                    maxSum=currsum;
                }
            }
        }
        System.out.println(maxSum);

    }
    public static void main(String args[]){
        int arr[]={-1,-2,6,-1,3};
        sumprefix(arr);
    }
    

}
