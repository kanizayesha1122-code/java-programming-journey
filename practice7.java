/*to calculate the are of a rectangle */
import java.util.Scanner;

public class practice7 {
   int length;
   int width;int area;

   static void main(String []args){

    practice7 obj=new practice7();
    Scanner sc=new Scanner(System.in);

    System.out.println("enter the length of the rectanhgle:");
    obj.length=sc.nextInt();
    System.out.println("enter the width of the rectangle:");
    obj.width=sc.nextInt();

    obj.area=obj.area(obj.length,obj.width);

    obj.display(obj.length,obj.width);

    sc.close();
   }
    
   /* Cannot make a static reference to the non-static 
    method display(int, int) from the type practice7
    main is static, so it runs without a practice7 
    object. But display(int, int) is an instance method, 
    so Java requires an object to call it. */


   void display(int length,int width){
    System.out.println("the area of the rectangle is:"+(length*width));
   }

   int area(int length,int width){
    return length*width;
   }
}
