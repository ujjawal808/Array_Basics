import java.util.Scanner;

public class pq_1 {
    public static boolean calDuplicate(int num[]){
        for(int i=0;i<num.length-1;i++){
            for(int j=i+1;j<num.length;j++){
                if(num[i]==num[j]){
                    return true;
                   
                }
            }


        }
        return false;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size=sc.nextInt();
        System.out.print("Enter the numbers of the array: ");
        int num[]=new int[size];
        for(int i=0;i<size;i++){
             num[i] = sc.nextInt();
            
        }
         System.out.println(calDuplicate(num));


    }
    
}
