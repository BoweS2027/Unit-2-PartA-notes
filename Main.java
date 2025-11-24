public class Main {

   public static void main(String []args) {
      //if statement: use boolean expression to make descisions about which code to execute
      double time = 7;
      if(time < 8){
         System.out.println("you can take the elevator");
      }
      else{
      System.out.println("you're. to late buddy'");
      }
      boolean heads = true;
      if(heads){
         System.out.println("flipped heads");
      }
      else{
         System.out.println("flipped tails");
      }
      //Multi-way selection
      int age = 123;
      boolean havePermit = true;
      System.out.println("Hi, I am the road test person.");
      if (age >= 16){
         System.out.println("old enough");
         if(havePermit){
            System.out.println("you can drive");
         }
      }
      else{
         System.out.println("too young");
      }
      //combound bolean ewpressions
      boolean cleanedRoom = true;
      boolean didHomework = false;
      //&& joins 2 expressions, requiring both of them to be true
      if (cleanedRoom && didHomework){
         System.out.println("go have fun");
      }
      //|| joins 2 expresions, requiring only one of them to be true
      if (cleanedRoom || didHomework){
         System.out.println("go have fun 2");
      }
      //! reverses the answer
      if(!didHomework){
         System.out.println("do your homework");
      }
      // important note about strings and other dat types
      // use .equals() instead of == and it is case sensative
      String course = "AP Comp Sci";
      if (course.equals("AP Comp Sci")){
         System.out.println("time to learn java");
      }
      if (course.equals("AP comp sci")){
         System.out.println("java java");
      }
      //counter controlled while loop
      int count = 1;
      // test condition
      while(count<=5){
         //loop until count gets to more than 5
         System.out.println(count);
         count++;
      }
      //for loops repeate a sertaint number of times
      //for(initialize; test; change)
      for(int i=5; i<=27; i++){
         System.out.println(i);
      }
      for(int i=10; i>0; i--){
         System.out.println(i);
         if (i==1){
            System.out.println("blast off");
         }
      }
      //use loop to itterate each charicter
      String name = "bowe";
      int finalIndex = name.length() - 1;
      System.out.println(finalIndex);
      // build reversed string using loop
      String reversed = "";
      for (int i = finalIndex; i>=0; i--){
         System.out.print(name.substring(i, i+1));
         reversed += name.substring(i, i+1);
      }
      System.out.println();
      System.out.println(reversed);
      //While loops can handle tasks other than when you know

      
   
   }
}
