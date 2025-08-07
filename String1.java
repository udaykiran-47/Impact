import java.util.*;
public class String1 {
    static String skip(String str){
        if(str.isEmpty()){
            return " ";
        }
        char ch=str.charAt(0);
        if(ch=='e'){
            return skip(str.substring(1));
        }
        else{
            return ch+skip(str.substring(1));
        }
    }
    public static void main(String...args){
       String str2=skip("Read me");
       System.out.println(str2.trim());
    }
}
