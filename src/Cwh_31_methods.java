
public class Cwh_31_methods {

    // Method definition
    static int logic(int x, int y) {
        int z;

        if (x > y) {
            z = x + y;      // if x is greater → sum
        }
        else {
            z = (x + y) * 5; // if not → sum * 5
        }

        x = 473;
        // changing x or y here will NOT affect 'a' or 'b' in main
        // because Java is pass-by-value for primitives

        return z; // return result
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 7;
        int c;

        // Method invocation using object creation.
        Cwh_31_methods obj = new Cwh_31_methods();     // object creation
        c = obj.logic(a, b);       //Mehtod calling upon an object

        // Or directly using static method without object:
        c = logic(a, b);

        // Shows original values are unchanged
        System.out.println(a + " " + b);

        // Second test case
        int a1 = 534;
        int b1 = 72;
        int c1;

        c1 = logic(a1, b1);

        // Display results
        System.out.println(c);
        System.out.println(c1);

        /*
        Since logic is static, you can call it without creating an object:
        c = logic(a, b);
        If it wasn’t static, you’d have to create an object:
         Cwh_31_methods obj = new Cwh_31_methods();
        c = obj.logic(a, b);
        */


    }
}











