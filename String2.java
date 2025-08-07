public class String2 {
    static String skip(String str){
        if(str.isEmpty()){
            return "";
        }
        char  ch=str.charAt(0);
        if(str.startsWith("kiran")){
            return skip(str.substring(5));
        }
        else{
            return ch+skip(str.substring(5));
        }
        }
    public static void main(String...args){
        String str2=skip("uday kiran");
        System.out.println(str2);
    }
}
//from a given string skip a word and print rest of the string
