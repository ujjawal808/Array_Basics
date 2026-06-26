public class pq_4 {
    public static int calWater(int num[]){
        int n=num.length;
        //Find left boundary.
        int leftMax[]=new int[n];
        leftMax[0]=num[0];
        for(int i=1;i<n;i++){
            leftMax[i]=Math.max(num[i],leftMax[i-1]);
        }
        // Right boundary
        int rightMax[]=new int[n];
        rightMax[n-1]=num[n-1];
        for(int i=n-2;i>=0;i--){
           rightMax[i]=Math.max(num[i],rightMax[i+1]);
        }
        // Trapped Water
        int trappedWater=0;
        for(int i=0;i<n;i++){
            int Waterlevel=Math.min(leftMax[i],rightMax[i]);
            trappedWater+=Waterlevel-num[i];
        }
        return trappedWater;
        
    }
    public static void main(String args[]){
        int num[]={0,1,0,2,1,0,1,3,2,1,2,1};
        // int num[]={4,2,0,3,2,5};
        System.out.println(calWater(num));
    }
    
}
