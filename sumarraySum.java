import java.util.*;
public class sumarraySum {
    public static void calSum(int num[]){
        int currSum=0;
        int maxSum= Integer.MIN_VALUE;
        for(int i=0;i<num.length;i++){
            for(int j=i;j<num.length;j++){
                currSum=0;
                for(int k=i;k<=j;k++){
                    currSum=currSum+num[k];
                }
                 System.out.println(currSum);
                if(currSum>maxSum){
                    maxSum=currSum;
                }
            }
        }
        System.out.println("Total maxSum is:"+ maxSum);
    }
    public static void main(String args[]){
        int num[]={1,-2,6,-1,3};
        calSum(num);
    }
    
}
