//import java.util.*;
public class Fact {
    public static int eval(int n){
        //int fact=1;
        // if(n==0 ||n==1){
        //     return 1;
        // }
        // else{
        //     return n*eval(n-1);
        // }
        if(n==0 || n==1){
            return 1;
        }
        else{
        int fact=1;
        for(int i=1;i<=n;i++){
           fact=fact*i;
           //n--;
        }
        return fact;
    }
    }
    public static void main(String...args){
        //Scanner sc=new Scanner(System.in);
        System.out.println(eval(5));
    }
    
}
