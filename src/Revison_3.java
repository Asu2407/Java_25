public class Revison_3 {
   public static void main(String[] args) {
      /* float sum = 0;
  float [] marks  = { 3, 23  , 44.44f , 34.4545f , 69.69669f };
    sum += (marks[0] + marks[1]+ marks[2]+ marks[3]+ marks[4]);
       System.out.println("The sum of the array is : "+ sum);
       //Printing all the element of the arrays!
     for(float element : marks){
         System.out.println(element);
     }


   // Check the given integer is present or not!
       int A = 45;
   int [] check = { 23 , 45 , 33 , 66 , 89};
   boolean found = false;
    for ( int element : check) {
        if (element == A) {
            found = true;
            break;
        }
    }
        if(found){
            System.out.println("Yes! It  is present!");
        }
        else{
            System.out.println("It is not present!");
        }

       int sum  = 0;
       int [] marks = { 55 , 66 , 77 ,79 , 99 };
       for(int element : marks){
           sum += element ;
       }
       System.out.println(sum/3);


//     Adding the two  matrix!
       int [][] mat1 = {{ 1 , -5 , 66} ,
                              { 4 , -6 , 8} } ;
       int [][] mat2 = {{ 10 , 5 , 6} ,
               { -4 , 6 , 18} } ;

      int[][] result  = {{ 0 ,0 ,0 },
                         { 0 , 0 , 0 }};








// Summing the matrix
   for(int i =0 ; i < mat1.length ; i++ ){
       for(int j = 0 ; j < mat1[i].length ; j++){

           result[i][j] = mat1[i][j] + mat2[i][j] ;
       }
       System.out.println();
   }
   // Printing the result :
       System.out.println("The sum of mat1 + mat2 is :");
       for(int i =0 ; i < result.length ; i++ ){
           for(int j = 0 ; j < result[i].length ; j++){
               System.out.print(result[i][j] + " ");


           }
           System.out.println();
       }






  // Write a java program to reverse an array!


      int [] reverse = { 3, 5 ,6 ,7 , 9};

        int l = reverse.length ;
          int m = Math.floorDiv( l , 2) ;
       int temp;
       // For loop will help to kept changing the value!
   for(int i = 0; i < m ; i++){
       temp = reverse[i];
       reverse[i] = reverse[l-i-1];
       reverse[l-i-1] = temp;
   }
      for(int element : reverse){
          System.out.print(element);
      }



     // Maximum element in an array!

       int[] arr = { 3 , 5 , 6 , 9};
       int max = arr[0];
      for(int i = 0; i < arr.length ; i++) {
          if (arr[i] > max){
              max = arr[i];
          }
      }
       System.out.println("Maximum element is: " + max);

           // Minimum element in an array!

          int[] arr2 = {3 , 55 ,-4 , -69 , 44 , 88};

         int min = arr2[0];
       for(int i = 0; i < arr2.length ; i++ ){

           if(  min > arr2[i] ){
               min = arr2[i];
           }

       }
       System.out.println("Minimum is :" + min);
*/

  // Array is sorted or not!

       int[] arr2 = {3 , 55 ,134 , 169 , 444 , 888};
   boolean isSorted = false;
       int min = arr2[0];
       for(int i = 0; i < arr2.length ; i++ ){

           if(  min > arr2[i] ){
             isSorted = false;
               break;
           }
       }
       if(isSorted){
           System.out.println("Sorted!");
       }
    else{
           System.out.println("Not Sorted!");
       }

    }
}
