
public class cwh_35_practice_set_on_methods {
    static void multiplication(int n) {
       /* for (int i = 1; i <= 10; i++) {
            System.out.format("%d X %d = %d\n", n, i, i * n);
        }*/
    }
    static void pattern1(int  n ){
        for (int i = 0 ; i < n ; i++){        // yae number of row ki bat kar rhe hai !
            for (int j = 0 ; j < i + 1 ; j++) {    // yae asterik kase orint hoga uski bat kar rhe hai !
                System.out.print("*");
            }
            System.out.println();
        }
    }
    // Sum(n) = 1+ 2 3+ 4+ ..... + n -1 + n
    // sum (n) = sum (n-1) + n
    // sum(3) = 3 +2 + sum (1)
    // sum (3)  = 3 + 2 + 1
    // Recursive method to calculate sum from 1 to n
    static int sumRec( int n ){
        //Base condition  of recursion for termination !
        if ( n == 1 ) {
            return 1;
        }
        return n + sumRec(n - 1);
    }

}
public static void main(String[] args) {
    // problem 01
    //  multiplication(7);


    // problem - 02
    // pattern1 ( 4 );

    // problem 03
    // what is happening it so confusing!
   // int c = cwh_35_practice_set_on_methods.sumRec( 4 );
   //System.out.println(c);

    // problem 05
   // 0, 1, 1, 2, 3, 5, 8, 13, 21  ----> fibonacci seires

     

}

