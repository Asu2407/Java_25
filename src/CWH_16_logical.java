import java.sql.SQLOutput;

public class CWH_16_logical {
    public static void main(String[] args) {
        System.out.println("For logical AND ....");
boolean a = true;
boolean b = false;
boolean c = true;
   if (a && b && c){
       System.out.println("Y");
   }

else{
       System.out.println("N");
   }

        System.out.println("For logical OR ....");
        boolean a1 = true;
        boolean b1 = false;
        boolean c1 = true;
        if (a1 || b1 || c1){
            System.out.println("Y");
        }

        else{
            System.out.println("N");
        }


        System.out.println("For logical NOT");
        System.out.print("Not(a) is");
        System.out.println(!a);
        System.out.println("Not(b) is");
        System.out.println(!b);

   // inverter hai yae
  // yaha a nad b pahle s define hai uper mae hi so dont get confused














    }
}
