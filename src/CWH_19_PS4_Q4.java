import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class CWH_19_PS4_Q4 {
    public static void main(String[] args) {

   //     METHOD 01

  /*
        System.out.println("Enter the date");


       Scanner sc = new Scanner(System.in);
       int date = sc.nextInt();
       if (date == 1){
           System.out.println("monday");
       }
       else if (date == 2){
           System.out.println("tuesday");
       }




        else if (date == 3) {
           System.out.println("wednesday");
       }

        else if (date == 4) {
           System.out.println("thursday");

       }

            else if (date == 5) {
           System.out.println("friday");

       }


               else if (date == 6) {
                       System.out.println("saturday");

                   }

  else  if(date == 7){
                       System.out.println("sunday");
                   }

    else {
                       System.out.println("invalid date! ");
                   }

*/


      //  quesstion 03
        // THE INCOME SLAB IS NOT THAT STRAGHT
     /*   System.out.println("enter your salary");
        sc = new Scanner(System.in);
        float salary = sc.nextFloat();
        float tax = 0.0f;
        if (salary < 2.5f){
            tax = tax + 0;
        }
        else  if (salary > 2.5f && salary <= 5f ){
            tax = tax + 0.05f*salary;;
        }
        else  if (salary>5f && salary <=10f){
            tax = tax + 0.05f *(5.0f - 2.5f);
            tax =  tax + 0.2f*(10.0f - 5.0f);

        }
        else if (salary > 10f) {
            tax = tax + 0.05f * (5.0f - 2.5f);
            tax = tax + 0.2f*(10.0f - 5.0f );
            tax = tax + 0.3f*(salary - 10.0f);

        }

        System.out.println("the total tax paid by the employee is :" + tax );

*/

//QUESTION 4 METHOD 2
        // heree we are using advance switch
        System.out.println("enter the day");
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();


        switch (day){
            case 1 -> System.out.println("monday");

            case 2 -> System.out.println("Tuesday");

            case 3 -> System.out.println("Wednesday");

            case 4 -> System.out.println("Thursday");

            case 5 -> System.out.println("Friday");

            case 6 -> System.out.println("Saturday");

            case 7 -> System.out.println("Sunday");
        }






















    }


}


