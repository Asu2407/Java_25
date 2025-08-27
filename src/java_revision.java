import java.util.Scanner;
// import is use to import the object like here we are importing scanner
public class java_revision {
    static class Employee4 {
        int id;
        String name;
        String grade;
        float percent;

        public String getName() {
            return name;
        }
        public int getId(){
            return id;
        }
        public String getGrade(){
            return grade;
        }
        public float getPercent(){
            return percent;
        }
    }
    public static void main(String[] args) {
      //  Scanner sc = new Scanner(System.in);
     //  System.out.println("enter number 1");
    //   float no1 = sc.nextFloat();
    //    System.out.println("enter number 2");
    //    float no2 = sc.nextFloat();


//       float z =( no1 )+( no2 ) ;

     //    System.out.println(z);

    //   System.out.println("name");
     //  System.out.println("enter the number");
      //  Scanner SC = new Scanner(System.in);
     //   String name =  SC.nextLine();
     //   System.out.println("  hey  "    +    name + "  have a good day  ");

      //  System.out.println(SC.hasNextInt());
 //    Scanner sc = new Scanner(System.in);
 //       System.out.println("enter  the value of v");
 //   float v = sc.nextFloat();
 //       System.out.println("enter the value if u");

   //     float u = sc.nextFloat();
    //    System.out.println("result");

    // float result = v*v - u*u;
   //    System.out.println(result);



        Employee4 aashish  = new Employee4();
         Employee4 pragati = new Employee4();


         aashish.name = "Aashish Mishra";
         aashish.grade = "A+";
         aashish.id = 1;


        pragati.name = "I dont know her!";
        pragati.grade = "B+";
       pragati.id = 4;
          String grade = aashish.getGrade();
          String grade2 = pragati.getGrade();
        System.out.println("THE Grade is :-" +    grade   );
        System.out.println("THE Grade is :-" +    grade2   );









    }













}
