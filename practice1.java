public class practice1 {
    int a;
    String name;
    int age;
    public static void main(String[] args) {
        /* int a; where int is the data type of the variable a and the variable a is the name of the variable 
        string name;
         where String is the data type of the variable name and the variable name is the name of the variable 
     int age; 
         practice1 obj=new practice1();
     obj.name="ayesha";
     obj.age=20;
     here we are initializing the instance variables 
      Here, name is a local variable, not an instance variable.

Why?

Because you declared it inside the main() method.

Local variables belong to the method in which they are declared. They cannot be accessed using obj.name.*/
    practice1 obj1=new practice1();
     obj1.name="ayesha";
     obj1.age=20; 
 practice1 obj2=new practice1();
     obj2.name="sara";
     obj2.age=22; 
     System.out.println(obj1.name);
     System.out.println(obj1.age);
     System.out.println(obj2.name);
    System.out.println(obj2.age);

}
    
}
