  public class Cwh_32_Method_overloading {

    static void foo(){
        System.out.println("good morning bro!");
    }

  static void foo(int a){
      System.out.println("Good morning " + a + " bro !");
  }

    static void foo(int a , int b ){
        System.out.println("Good morning " + a + " bro !");
        System.out.println("Good morning " + b + " bro !");
    }

    static void foo(int a , int b , int c ){       // yaha void ki jagah int kar dia to  u error produce karega
        System.out.println("Good morning " + a + " bro !");
        System.out.println("Good morning " + b + " bro !");
        System.out.println(c);
    }




      //   static void  change (int[] a){
      //       a = 98;
     //  }

    static void  change2 (int [] arr){
        arr [0] = 98;
    }
    static void tellJoke(){

        System.out.println("I invented a new world!/n" +
                        "plagiarism");
    }
   // static method se static method directly call kar sakte ho nhi to object bana parega.
    public static void main(String[] args) {
       // tellJoke();



         // case 1 --> changing the integer ( it does not change)
   //       int x = 45;
    //      change(x);
    //    System.out.println("the value of x after running change is :" + x);
    // value of x does not change copy of value sent                   │
        //      │  → changes happen to local copy only    │
        //      │  → x in main remains 45




        //case 2 --> changing the array
       // int [] marks = { 12, 22 , 34 , 45 , 46 , 88 };
       //      change2(marks);
          //  System.out.println("the value of x after running change is :" + marks[0]);
          //Reference (address) is copied → method can modify the actual object.







   // yes the value will change explanation
        // Step 1 - jab bhi ham int [] marks = {     } ,likhate hai to ak array object banta hai
        // and marks ak referance hai and marks store karta hai u object ka adress
        // step 2 - jab bhi ham change2(marks) likhte hai to array ka adress change2 ko transfer ho jata hai
        //step 3 - kyo ki change 2 mae marks ka referance gya hai too u usi object ka bat kar rha ha
        //and arr[] bhi usi ki bat ka rha hai
            // hamne object ki copy bna kae pass nhi ki hai hamne referance ki copy dii hai and arr bhi usi array ki
        // bat kar hai and u easily change ho jye ga agar ham change karna chahte hai




        // Method Overloading

        foo();
          foo ( 3000 );
       foo( 3000 , 5000);    // arguments are actual value ! where as a and b are parameter!

// just enter the value it will self justify itself as  a and b.




















    }
}
