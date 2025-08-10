public class Cwh_34_recursion {
    static int factorial(int n) {
        // factorial(n) = n * n-1* n-2*.......*1
        // factorial(5) = 5*4*3*2*1 = 120
        // factorial(n) = n * factorial(n-1)
        // factorial (0) = 1
        if (n == 0 || n == 1) {
            return 1;
        }
        else{
            return n * factorial( n - 1 );    // recursive call
        }
    }
    public static void main(String[] args) {
         int n = 4;
        System.out.println("The value of factorial n is : "  + factorial(n));


    }
}
