class MyClass {
    // Private variables (data hiding)
     int age;
     String name;
     String erp;

    // Getter for myInt
    public int getAge() {
        return age;
    }

    // Setter for myInt
    public void setAge(int myInt) {
        this.age= myInt;
    }

    // Getter for myString
    public String getName() {
        return name;
    }

    // Setter for myString
    public void setName(String myString) {
        this.name = myString;
    }
    public String getErp(){
        return erp;
    }
    public void setErp(String erp){
        this.erp=erp;
    }
}
public class Demo1 {
    public static void main(String...args){
        MyClass obj = new MyClass();

        // Set values using setter methods
        obj.setAge(20);
        obj.setName("Uday");
        obj.setErp("2203031240452");

        // Get values using getter methods
        int intValue = obj.getAge();
        String stringValue = obj.getName();
        String val=obj.getErp();

        // Print the values
        System.out.println("myAge: " + intValue);
        System.out.println("myName: " + stringValue);
        System.out.println("ERP Number: "+ val);

}

}
