import java.util.*;
public class subArray {
    public static void calArray(int num[]){
        for(int i=0;i<num.length;i++){//2
            int start=i;
            for(int j=i;j<num.length;j++){//2,4,6,8,10
                int end=j;
                for(int k=start;k<=end;k++){//subarray 
                    System.out.print(num[k]+" ");

                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int num[]={2,4,6,8,10};
        calArray(num);
    }
    
}
