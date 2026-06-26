import java.util.*;
public class kadanesSum {//kadanes rule says that if a num is -ve then we will give zero value to that no
    public static void calSum(int num[]){
        int currsum=0;
        int maxsum=Integer.MIN_VALUE;//-infinity
        for(int i=0;i<num.length;i++){
            currsum=currsum+num[i];
            if(currsum<0){
                currsum=0;
            }
            maxsum=Math.max(currsum,maxsum);
        }
        System.out.println("Max subArray is:"+ maxsum);


    }
    public static void main(String args[]){
        // int num[]={-2,-3,4,-1,-2,1,5,-3};
        int num[]={1,-2,6,-1,3};
        calSum(num);
    }
    
}
