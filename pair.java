import java.util.*;
public class pair {
    public static void calPairs(int num[]){
        int tp=0;//To calculate total no. of pairs 
        for(int i=0;i<num.length;i++){
            int current=num[i];//2,4,6,8,10
            for(int j=i+1;j<num.length;j++){
                System.out.print("("+current+","+num[j]+")");
                tp++;
            }
            System.out.println();
        
        }
        System.out.println("Total no of pairs is:"+ tp);

    }
    public static void main(String args[]){
        int num[]={2,4,6,8,10};
        calPairs(num);

    }
    
}
