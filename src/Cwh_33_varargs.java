

public class Cwh_33_varargs {

   // static  int sum (int a , int b){
   //     return a + b ;
  //  }


   // static  int sum (int a , int b , int c){
  //      return a + b+ c;
  //  }
  //  static  int sum (int a , int b , int c , int d){
   //     return a + b+ c + d;
  //  }

 public  static int sum (int x , int ... arr){
        //  Available as int [] arr;
        int result  = 0;
       for(int a : arr){
           result += a;
           // result = result + a
           // sum is a name of function!
       }
         return result;
    }

    public static void main(String[] args) {

      System.out.println("Welcome to varargs tutorial ");
        System.out.println("the sum of 4 and 5 is :" + sum( 4 , 5));
            System.out.println("the sum of  4 , 3 , 5 is :" + sum ( 4 , 5  , 6 ));
        System.out.println("the sum of 2 , 4 ,5  ,7 is :" + sum ( 2 ,222 , 4 , 5 , 7 ));
        System.out.println("the sum of nothing is : " + sum( 100));

    // itne sare method ko likhne ki jarurat nhi thi ham  "varags" ka use kar sakte hai!
       // ham ne array kae argument maee kuch dia hi nhii then it will give 0! Lekin agar ham chahte hai
        // hame ak na ak parameter dena hi pare then :  now there is no ' x ' because of being empty array
        // that's why it will give you an error !

    }
   // int... arr  It is the sign of variable argument.

}
