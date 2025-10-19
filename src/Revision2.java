public class Revision2 {
 //  static int factorial(int n){
       //Base condition
   // if (n == 0 || n == 1)
  //      return 1;
      // Recursive function!
     //   return n * factorial(n-1);

   // }


    public static void main(String[] args) {

        // Income Tax Slab
    // float income = 0.0f;

















     /*  // First N Natural Number!
       int i = 0;
       int n= 44;
        do {
            System.out.println(i++);
        }while(i <= n );


        for ( int m = 45 ; m > 0 ; m--){
            System.out.println(m);
        }

       int n = 4;
       for(int i = 1 ; i <= n ; i++) {
       for(int j = 1;  j <= n-i+1  ; j++) {
           System.out.print("*");
       }
           System.out.println();
       }

       int n = 24;
       int sum = 0;
     for( int i = 0; i<=n; i+=2 ) {

   sum += i;

     }
       System.out.println("The sum of all even no.  :" + sum );

       // Multiplication Table of 10 in Reverse order!
  int n = 10;

  for (int i = 10; i > 0 ; i-- ){

    //  System.out.println(i*n);
      System.out.printf("%d x %d = %d \n" , n , i , n*i);
}

     // Factorial of a given number using recursion!
   // int num = 5;
   // Calling the recursive function!
  // int result = factorial(num);
      //  System.out.println("The factorial of "+ num + " is : " + result);

        // Factorial of a number using for loop!


   int n = 5;
   int fact  = 1;
   for (int i = 1; i <= n && i>0 ; i++){
      fact = fact * i ;
   }
        System.out.println(fact);
*/

   // Sum of number occuring in the multiplication table of 8!
         int sum = 0;
         int n = 8;
         int multi = 0;
         for ( int i = 1 ; i <= 10 ; i++){
             System.out.printf("%d * %d = %d \n " , n , i , n*i);
              sum += n*i ;
         }
        System.out.println("The sum of the multiple  of 8 is : " + sum);
    }
}
