public class prefix {
    public static void sum(int num[]){
        int cursum=0;
        int max=Integer.MIN_VALUE;
        int prefix[]=new int[num.length];
        prefix[0]=num[0];
        for(int i=1;i<num.length;i++){
            prefix[i]=prefix[i-1]+num[i];
        }
        for(int i=0;i<num.length;i++){
            for(int j=i;j<num.length;j++){
                cursum=i==0?prefix[j]:prefix[j]-prefix[i-1];
                if(max<cursum){
                    max=cursum;
                }

            }
        }
        System.out.println(max);
    }
    public static void main(String args[]){
        int num[]={1,-2,6,-1,3};
        sum(num);

    }
    
}
