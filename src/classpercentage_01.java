import java.util.Scanner;

public class classpercentage_01 {
    public static void main(String[] args) {


        System.out.println("input from the user out of 100 ");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number 1");
        int x = sc.nextInt();
        System.out.println("enter number 2");
        int y = sc.nextInt();
        System.out.println("enter number 3");
        int z = sc.nextInt();
        System.out.println("enter number 4");
        int u = sc.nextInt();
        System.out.println("enter number 5");

        int m = sc.nextInt();

       int avg= (x+y+z+u+m);
       float percentage = avg*100/500;
        System.out.println("percentage : ");
        System.out.println(percentage);


    }


}
