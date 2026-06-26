// For all -ve number
public class kadanes {
    public static void kadanesSum(int arr[]){
       
         int cs=0;
            int maxsum=arr[0];
        
        for(int i=1;i<arr.length;i++){
           
            cs=cs+arr[i];
            // if(cs<0){
            //     cs=0;
            // }
          
             maxsum=Math.max(cs,maxsum);
        }
        System.out.println(maxsum);
    }
    public static void main(String args[]){
        int arr[]={-6,-2,-3,-4,-5};
        kadanesSum(arr);
    }
    
}
