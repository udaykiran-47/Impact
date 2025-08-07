public class Main {
    public static void main(String[] args) {
        String[] myArray = {"abc", "def", "ghi"};
        String[] reversedArray = reverseStringsInArray(myArray);
        for (String s : reversedArray) {
            System.out.print(s + " "); // Output: cba fed ihg
        }
    }

    public static String[] reverseStringsInArray(String[] arr) {
        String[] reversedArr = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversedArr[i] = new StringBuilder(arr[i]).reverse().toString();
        }
        return reversedArr;
    }
}
