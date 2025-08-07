public class Triangle {
    public static void main(String... args){
        int a=12;
        int b=10;
        int c=11;
        if(a==b && b==c && c==a){
            System.out.println("Equilateral Triangle");
        }
        else if(a==b || b==c ||c==a){
            System.out.println("isosceles");
        }
        else if(!(a==b && b==c && c==a)){
            System.out.println("scalene");
        }

    }
}
