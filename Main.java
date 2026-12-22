public /*static*/ class Main/*where static is the illegal modifier for the class Main; only public, abstract & final are permitted */
 { /*this is the main class in which all the code will be written
    * a class contains methods also known as functions which are block of code that perform 
    *some tasks and attributes meaning the qualities of obj whre the obj are the things that can be
    *created from that class */

    /*where the pubic is the access modifier which shows the visibility of the class that this class can be 
    accessible from anywhere and by default if no access modifier is specified  then it is taken as package-private */
     /* where the private is the access modifier which shows the visibility of the class that this class can be 
     accessible only within the same class */

    /*and main is the name of the class */
        int a=10; /*where int is the data type of the variable a and the variable a is the name of the variable */
        String name="John"; /*where String is the data type of the variable name and the variable name is the name of the variable */
        int age=20;
        /*these variable are the attributes of the class */

public  void main(String[] args){    /*where void is the return type nd the main is the name of themethod 
    and the string is the type of the parameter*/
     System.out.println("hello world"); /*where this statement cant be written without the method and all instructions must be
     be written here */
    System.out.println(a);
    System.out.println(name);
    System.out.println(age);
    /*Static methods cannot directly access instance variables.thats why we getteing an error so we can either make the
    objects in the main method nd then access the attributes using that objects or remove the static from the main method */
 /*- Instance variables belong to an object.
- Static methods belong to the class itself.
- Java needs an object to access instance variables. */
/* Instance attributes belong to objects, not directly to the class itself. */
    staticpractice();
    instancepractice2();
     /*calling the static method we msut call the method  or else it wouldnt run*/
}
public static void staticpractice(){
    /* This is a static method that can be called without creating an object of the class since this methood reference the class itself 
but in order to access instance variables, we need to create an object of the class as we cant print or use the vriables directly with a static method
*/
      Main intro1 = new Main(); /*creating an object of the class Main */
         /*here we created an object for the static class where we can use the attributes of the main cllass directtly
         whhre main is the name f the class and intro1 is the object and the new keyword is used to create the object and the main() 	Calls the constructor */
      /*Creating an object does NOT automatically mean the method will run. The method itself must first be called.*/
      Main intro2 = new Main();
      System.out.println(intro1.a); /*accessing the instance variable a using the object*/
      System.out.println(intro1.name);
      System.out.println(intro1.age);
      /*where intro1 is the object and the variables are the attributes meaning the attributes from that object */
      System.out.println(intro2.a); /*accessing the instance variable a using the object*/
      System.out.println(intro2.name);
      System.out.println(intro2.age);
}
public void instancepractice2(){ /*made it public to call this in another method */
    int b=10;
    String name="ayesha";
     /*where int is the data type of the variable a and the variable a is the name of the variable */
    System.out.println(b);
    System.out.println(name);
    System.out.println(age);
   
}
}

