public class Armstrong {
    public static void main(String...args){
        int n=153;
        int res=0;
        int rem=0;
        while(n>0){
            rem=n%10;
            n=n/10;
            rem=rem*rem*rem;
            res=res+rem;
        }
        n=res;
        System.out.println(res);
        if(res==n){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}
