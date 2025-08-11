
import java.util.Random;
import java.util.Scanner;

public class Stone_paper_secissor {
    public static void main(String[] args) {

        Random rm = new Random();
        Scanner sc = new Scanner(System.in);
       while(true) {
           int max = 3;
           int min = 1;

           int random = rm.nextInt(max - min + 1) + min;

           System.out.println("Enter a random no btw 1-3 : " + random);


           if (random == 1) {
               System.out.println("stone");
           } else if (random == 2) {
               System.out.println("paper");
           } else if (random == 3) {
               System.out.println("sessior");
           } else {
               System.out.println("invalid!");
           }


// value entered by me

           System.out.println("Enter the number");

           int a = sc.nextInt();

           if (a == 1) {
               System.out.println("stone");
           } else if (a == 2) {
               System.out.println("paper");
           } else if (a == 3) {
               System.out.println("sessior");
           } else {
               System.out.println("invalid!");
           }


//Decleration of the winner!

           if (random == a) {
               System.out.println("Tie");
           } else if (random == 1 && a == 2) {
               System.out.println("you win");
           } else if (random == 2 && a == 1) {
               System.out.println("computer win");
           } else if (random == 1 && a == 3) {
               System.out.println("computer win");
           } else if (random == 3 && a == 1) {
               System.out.println("you win");
           } else if (random == 2 && a == 3) {
               System.out.println("you win");
           } else if (random == 3 && a == 2) {
               System.out.println("computer win");
           }
           System.out.println("Do you want to play again: (yes/no):");
           String choice = sc.next();
           if (choice.equalsIgnoreCase("yes")) {
               System.out.println("Lets play");
               continue;
           } else {
               System.out.println("game over!");
               break;
           }
       }


// complete the stone secissor game

     // write code efficiently!



    }
}
