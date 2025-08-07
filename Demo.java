class Q2{
    //static block
    static {
        System.out.println("Static");

    }
    //constructor
    Q2(){
       System.out.println("constructor"); 
    }
    //static method block
    static void name(){

    }
}
public class Demo {
    public static void main(String...args){
        //object creation
        Q2 d1=new Q2();
        Q2 d2=new Q2();
    }
}
/* STATIC BLOCK AND CONSTRUCTOR
Static  act as instance to the method
Static method can called by class name
constructors are used to initialize the objects
for every class there will be a default constructor whenever we create an object constructor will be called
then object will be created
constructor having class name and method properties
Static block is created with static keyword
it will call automatically no need to call with either object or class
=========STATIC METHOD======
for static method no need to call with object you can directly call with class name,here static is act as instance

 */
