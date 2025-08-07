import java.util.Scanner;
public class Switch {
    public static void  main(String...args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        switch(n){
            case 1:System.out.println("MOnday");
            break;
            case 2:System.out.println("Tuesday");
            break;
            case 3:System.out.println("Wednesday");
            break;
            case 4:System.out.println("Thrusday");
            break;
            case 5:System.out.println("Friday");
            break;
            case 6:System.out.println("Saturday");
            default:
            System.out.println("Invalid input");
            break;
        }
    }
}
