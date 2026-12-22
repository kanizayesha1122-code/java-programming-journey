public class practice2 {
    void instancepractice1(){ /*made it public to call this in another method */
      String name="ayesha";
      int age=20;
      double temperature=36.5;
      boolean israining=true;
      System.out.println(name);
      System.out.println(age);
      System.out.println(temperature);
      System.out.println(israining);
    }
      /*didnt  run bcz the min method is the entry point in the program so the ethod ist executed we cn either call this method in a main methd o make it main
      */
    void main(String[] args){
        instancepractice1();
    }

}
