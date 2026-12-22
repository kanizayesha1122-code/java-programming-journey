/*Instance variables belong to objects, whereas static methods belong to the class. */

import java.util.Scanner;

/* This is a simple Java program to demonstrate the use of variables and user input 
where import ell the java to import the class from another package 
java.util is a built-in Java package.
Scanner is a class that allows us to take input.*/
public class practice5 {
    int age;
    String name;
    public static void main(String[]args){

 /*We don't make main static because of the Scanner class.
  We make main static because of how Java starts executing a program. 
  When you run a Java program, Java looks for the main method as its starting point.

Because main is static, Java can execute it without first creating an object of practice5.
so inorder to use this methd we make it static so that the java wouldnt first
 create an object of the class practice5 and then call the main 
 method but if we make it non-static then java would first create an object of the 
 class practice5 and then call the main method so we make it static so 
 that java can execute it without first creating an object of practice5.
Imagine if main were not static:

  */
 practice5 ob1=new practice5();

       /*as scanner is a class so we creaate an object of Scanner class */  
       Scanner in= new Scanner(System.in); 
       /*where new is a keyword to create an object
        and the Scanner is the name of the class and input is the name of the object 
        and System.in is the input stream that takes input from the user*/

    /*WE Write an output statement to ask for an input 1st
     and then use the Scanner object to read the input */
     
     System.out.println("enter your name:");

     ob1.name=in.nextLine();
     
     /*where in is the object of the 
     Scanner class and nextLine() is a method of the Scanner class 
     that reads a line of text from the user and assigns it to the variable name*/
     System.out.println(ob1.name);
    in.close();
    }
    /*- new Scanner(System.in) opens a resource for reading input.
- in.close() closes that resource when you're finished. */
}
