 import java.util.*;
 public class largestno {
    public static int getLargest(int num[]){
        int largest=Integer.MIN_VALUE;//min value means -infinity
        for(int i=0;i<num.length;i++){
            if(num[i]>largest){
                largest=num[i];
            }
        }
        return largest;
    }
    public static void main(String args[]){
         int num[]={1,2,6,3,5};
        System.out.println("Largest value is :"+ getLargest(num));
    }
    
}
