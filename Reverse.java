import java.util.*;
public class Reverse {

    public static void swap(char[] arr, int i,int j){

        char temp= arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
    }

    public static void reverseArr( char [] arr){
        int i=0,j=arr.length-1;
        while(i<j){
        swap (arr,i,j);   
           i++;
           j--;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String h="hghhjj";
        char [] arr= h.toCharArray();
        reverseArr(arr);

        

        }
        

    }