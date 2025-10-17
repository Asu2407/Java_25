import java.util.Scanner;

public class Revision {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
     /*  System.out.println("Enter the number !");


        if ( sc.hasNextInt() ){
           System.out.println("It is an integer!");
       }
        else {
           System.out.println("It is not an integer !\n");
       }
        sc.next();
        // It will cleat the previous output and help us to use scanner class again!
       System.out.println("Enter the number!");
       int y = 45;

       int x = sc.nextInt();


        if(x > y ){
            System.out.println("It is greater than the user input number!");
        }
       else{
            System.out.println("It is not greater than input by the user!");
        }

      //Encrypted Grade!
       System.out.println("Enter your grade (A / B / C / ....) ");
       char grade = sc.next().charAt(0);
       //It (0) represent to read only the first character of the word!
       //In other words, your computer doesn’t actually store letters or symbols
       // — it stores numbers.
       //ASCII is the system that maps those numbers to characters.



     char ungrade = (char)(grade - 8);


       System.out.println("The Unencripted grade : " + ungrade);

       int v = 34;
       int u = 35;
       int s  = 22;
       int a = -2;
       System.out.println("The value of the integer is:");
       System.out.println((v*v - u*u)/2*a*s);
      String name = "Aashish Kumar";
       System.out.printf(" Hello %s , Thanks a lot! ", name);

       // Replace Space with Underscore!
      String name2 = "  Hey  I  AM  AASHISH   ";
      name2 = name2.replace ( " " , " - " );
       System.out.println(name2);

       // Detect the double and triple space!
       String mystring = "  Hey   i am Aashish";
       System.out.println(mystring.indexOf("  "));
       System.out.println(mystring.indexOf("   "));

      */
       System.out.println("Enter the max marks per subject!");
       int max = sc.nextInt();
       System.out.println("Enter the sub1 marks!");
       int sub1 = sc.nextInt();
       System.out.println("Enter the sub2 marks!");
       int sub2 = sc.nextInt();
       System.out.println("Enter the sub3 marks!");
       int sub3 = sc.nextInt();
       int Rtotal = 3*max;
       int Ototal = sub1 + sub2 + sub3;
       if(Ototal > 0.4*max && sub1  > (0.33*max) && sub2  > (0.33*max) && sub3  > (0.33*max) && Ototal <= Rtotal){
           System.out.println("You have cleared the overall cutoff as well as subwise");
       }
      else{
           System.out.println("You failed in the examination!");
       }


   }
}
