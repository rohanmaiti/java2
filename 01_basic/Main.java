public class Main { 
    public static void main (String []args) {

        // ***** MODULE-1 (Variable, literals and rules)  ******

        // * Printing something in terminal 
        // System.out.println("Hello Rohan");

        // * Datatypes in java
        //   1. premitive (8) ||  [byte ,short , int , long], [float , double], char, boolean
        //   2. non premitive || any user define Class, Wrapper Class, String , Array , Interface , Enum , Collections

        // * Difference between Primitive vs Non primitive --> discuss with (call by value) and (call by reference)
        /* * Primitive is call by value and non primitive is call by referance
        
            * Primitive => Basic, built-in data types provided by Java
            * Non-Primitive => Complex data types that reference objects in memory
        */
        

        // * What is a literal ?
        // >> the assigned value to a variable is called literal. Ex- int a = 10; here 10 is a integer literal 

        // * integer literals
        int i = 10;
        System.out.println("integer literal = " + i);

        byte b = 12;
        System.out.println("byte literal = " + b);

        short s = 2;
        System.out.println("short literal = " + s);

        double d = 2.55;
        System.out.println("double literal = " + d);

        boolean bo = true;
        System.out.println("boolean literal = "+ bo);

        char c = 'c';
        System.out.println("character literal = " + c);


        int uninit; // defining a variable without initialisation is okay in java;
        // System.out.println(uninit); // but accessing that variable will lead to an error 

        // * Some important literals that has exceptions
        long l = 10002929299292l; // ** Notice, the use of L at the end of -10002929. This represents that it's an integer of the long type. */
        System.out.println("long literal " + l);

        
        float f = 2.33f; // * for float variables, we have to explicitely write 'f' at the last to tell the JVM that it is a float variable
        System.out.println("float literal" + f);


        // ** Primitive data_types. Ex- Class, when ever you pass or assign value then it's reference got shared or assigned 

        class A {
            int n;
        }

        A obj1 = new A();
        obj1.n = 10;
        A obj2 = new A();
        obj2 = obj1; // it is not copy constructor | obj2 is pointing to the  obj so any change would affect both

        obj2.n = 100;
        System.out.println(obj1.n);
        System.out.println(obj2.n);




    }
}