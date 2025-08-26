import java.util.Scanner;

public class Cwh_29_practice_set_6 {
    public static void main(String[] args) {

        // question 1

        //      float [] marks = {25.45f , 56.77f ,22.69f , 56.89f , 69.69f} ;
        // for(float element: marks){
        //     System.out.println(element);
        // }
        // System.out.println("sum of the number is:");
        // float sum = (marks[0]+ marks[1] + marks[2]+marks[3] +marks[4]);
        // System.out.println(sum);

        //  question 1 Method 2

    // Without printing the number ---->
        // float [] marks = {25.45f , 56.77f ,22.69f , 56.89f , 69.69f} ;
        //
        // System.out.println("sum of the number is:");
        //  float sum = (marks[0]+ marks[1] + marks[2]+marks[3] +marks[4]);
        //  System.out.println(sum);




        // question 1  method 3 -----> best

      /*   float [] marks = {25.45f , 56.77f ,22.69f , 56.89f , 69.69f} ;
         float sum = 0;
         for(float element: marks){
            sum = sum + element;

           }
        System.out.println("The value of sum is" + sum );
*/


        // question 2


      /*  float [] marks = {25.45f , 56.77f ,22.69f , 56.89f , 69.69f} ;
        float num = 56.89f ;
        boolean isInArray = false;
        for(float element: marks){
            if(num == element){
                isInArray = true;
                break;
            }

        }
        if(isInArray) {
            System.out.println("The value is present in the array");
        }
       else {
            System.out.println("It is not present in the array");
        }

     // EXPLANATION
        // FIRST WE make an array named it as marks  then we make a num 56.77f and
        // hamne by default keh dia ki yae array mae haa hi nhi and agar yae hai too isko sabit karna parega
        //Sabit karne kae lai ham isko iterate karenge and num == elemeent hua kabhi to kah denge haa yae array mae hai yae
        // Or agar yae array mae hai to ham nhi chahte ki agae check ho isliye ham "break" ka use karenge

         */
  // Question 3


     /*   float [] marks = {25.45f , 56.77f ,22.69f , 56.89f , 69.69f} ;
            float sum = 0;
            for(float element: marks){
            sum = sum + element;

            }
        System.out.println("the value of average marks is" + sum/marks.length);




    //Question 04

        //learn how to make 2-D array matrix!

        int  [][] mat1 = { {1  ,2  , 3},     // index 0
                { 4  , 5  , 6  }  };         // index 1

        int  [][] mat2 = { {3  ,7  , 9},
                { -10  , 3  , -5  }  };

     int [][] result = {{0, 0,  0},                 //Stores the sum of mat1 and mat2.

                                                      //Starts off filled with zeros.
                          { 0,  0,  0,} };

     // Its better to use "for loop" instead  of "for each loop" .
       for(int i = 0; i< mat1.length; i++){   //row number of times and total row is 2
          for (int j  = 0; j< mat1[i].length ; j++){    // Coloumn number of times and it is 3 for a given row!

              System.out.format("setting value for i = %d and j = %d\n" , i , j);
              result[i][j] = mat1[i][j]  + mat2[i][j];

               //%d means “insert an integer here.”

    //The comma-separated list i, j after the string tells Java which values to substitute in order.

          }
       }

  // Hamko i ko chalana hai mat1 kae length tk k bar i ki value '0' hogi ak bar i ki value '1' hogi.
        // To jab i ki value '0' hogi tak 'j' ko chaloo '0' se mat 1 kae length tak
  // we can also make it print



              // PRINTING THE ELEMENT OF A 2-D ARRAY

        for(int i = 0; i< mat1.length; i++) {   //row number of times and total row is 2
            for (int j = 0; j < mat1[i].length; j++) {
                                                                     //mat1[i].length = 3 (number of columns in each row)
                System.out.print(result[i][j] + " ");
                result[i][j] = mat1[i][j] + mat2[i][j];
            }
  // yaha isne ak row kae lia saare element ko print kar dia hai or agar agla row kae lia new line chaiye tab
            // then we will use
            System.out.println(" ");    // PRINT A NEW LINE
        }

*/


      // QUESTION 05

     // FIRST MAKE AN ARRAY AND THEN REVERSE IT

        // ISME HAM KHA TK JANA HAI YAE JANA KAE LIA [LENGTH/2] WHERE [] IS GREATEST INTEGER
   /*     int [] arr = {1 , 21 ,3  ,5  , 69 , 77};
        int l = arr.length;
       int n =  Math.floorDiv( l , 2);      // floordiv divide l/2 and return an integer!
       int temp ;
        for (int i = 0; i < n; i++){
              // Swap a[i] and a[l-1-i]
   // here we will see how to swap the value  if we replace 3 with 4 then 3 will be lost in a box so we will
            // just create another box so that we can swap it by taking the no in that box alternatively

            //   a    b   temp
            // |3|  |4|  ||
     temp  = arr[i];  //   ||  |4| |3| Creates a temporary variable to store one element during swapping.

                             //   Without temp, one value would be lost when overwritten.
            arr[i]  = arr[l-i-1];            //    |4|  ||  |3|
            arr[l-i-1] =  temp ;            // now finally it will become |4|  |3|  ||

        }
          // Displaying the array
        for(int element: arr){
            System.out.print(element + " ");
        }

*/

   // question 6
   /*      int [] arr = {1 ,23 ,44 ,2400 ,57 , -99 , 56};
         int max = Integer.MIN_VALUE;

        // Integer.MIN_VALUE is the smallest possible integer value in Java.

     //This starts us off at the lowest possible value, so any number in the array will be bigger.



            // IT will work for both positive and negative integer.

      //   int max = 0; Yae sirf positive integer kae lia tha
         for(int e : arr ){
             if (e>max){
                 max = e;   // iska matalb raste mae agar aasa koi bhi element milta hai jo pahle
                 // sabhi se bara hoga u hamara naya max ho jaye ga
             }
         }

        System.out.println(" The will be the max value in the array :" + max);
*/

   // question 07
        int [] array = { 55 , 54 , 666 , 88 , 395};
     int min = Integer.MAX_VALUE;
        for(int x : array){
            if (x < min) {
                min = x;
            }
        }

        System.out.println("This will be the min value :-   " + min );




    // Question  07

        // array is sortd means does it is in increasing order
         boolean isSorted = false;
         // Hamne true bol dia ab agar nhi hai to usko proof karnna hoga.
        int [] arr = {1 ,23 ,44 ,2400 ,57 , -99 , 56};
   for ( int i = 0 ; i< arr.length-1 ; i++){
       // sabke right wale se check kar rhe the but last mae uska right koi hai hi nhi to
       //   '-1' lagana hoga ni to error aa jaye gaa



       if (arr[i] > arr[i+1]){
           isSorted = false;
           break;
       }

   }
          if(isSorted){
              System.out.println("The array is sorted");
          }

    else {
              System.out.println("The array is not sorted");
          }











    }
}
