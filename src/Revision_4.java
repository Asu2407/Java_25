public class Revision_4 {

    static void pattern1(int n){

      /*  for(int i = 0; i < n ; i++ ){
            for( int j = 0; j < i + 1 ; j++ ){
                System.out.print("*");
            }
            System.out.println();
        }


        for(int i = 0; i < n ; i++ ){
            for( int j = 0; j < n-i +1 ; j++ ){
                System.out.print("*");
            }
            System.out.println();
        }
        */



    }

    /* static void multiplication(int n) {

        for (int i = 1; i <= 10; i++) {
            System.out.printf(" %d x %d = %d\n " , n, i, n * i);
        }

    }

    static void sum(int n ){
        int sum = 0;
        for(int i = 1 ; i <= n ; i++){
            sum += i;
        }
        System.out.println(sum);
    }

    static int fibonacci(int n ){
        if(n == 1){
            return 1;
        }
        return (n-1) + (n-2) ;
    }
*/
    static double Converter(int C){

       double  F =  (C * 1.8) + 32;
        return F;




    }
    public static void main(String[] args) {
     //   multiplication(89);

   // Printing the pattern  using the recursive function!

 //  pattern1(4);
   //sum(55);
      // Fibonacci series
     //   System.out.println(fibonacci(78));
        System.out.println( Converter(273));
    }
}
