import java.util.Scanner;

public class practice6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the name:");
        String name=sc.nextLine();  
        
        /*nextLine() method is used to read the whole line of input
         including spaces. It reads the input until the user presses Enter key.*/
       

         System.out.println("enter the age");
        int age=sc.nextInt();

        /*and sc is the object of the scaer class  while nextint and 
        nextLine are the methods called on the object sc of the Scanner class.
        the nextint method is used to read an integer value from the user.*/

    display(name,age);


    sc.close();

}
 static void display(String n, int a){
    System.out.println("Name: " + n);
    System.out.println("Age: " + a);

 }
}
