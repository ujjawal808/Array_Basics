import java.util.*;
public class pqTrapped {
    public static void caltrapped(int height[]){
        int n=height.length;
        int width=2;
        //leftboundary
        int left[]=new int[n];
        left[0]=height[0];
        for(int i=1;i<n;i++){
           left[i]=Math.max(height[i],left[i-1]);

                }
                int right[]=new int[n];
                right[n-1]=height[n-1];
                for(int i=n-2;i>=0;i--){
                    right[i]=Math.max(height[i],right[i+1]);
                }
                int trappedwaterr=0;
                for(int i=0;i<n;i++){
                    int waterlevell=Math.min(left[i],right[i]);

                    trappedwaterr+=waterlevell-height[i];
                }
                trappedwaterr*=width;
            
                System.out.println(trappedwaterr);
    }
    public static void main(String args[]){
        int height[]={2,6,8,0,1,5};
        caltrapped(height);

    }
    
}

