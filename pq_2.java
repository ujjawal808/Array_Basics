public class pq_2 {
    public static int calArray(int num[],int key){
        for(int i=0;i<num.length;i++){
            if(num[i]==key){
                return i;
            }
        }
        return -1;
        
    }
    public static void main(String args[]){
        int num[]={5,7,9,11,15};
        int key=9;
        System.out.println(calArray(num, key));
    }
    
}
