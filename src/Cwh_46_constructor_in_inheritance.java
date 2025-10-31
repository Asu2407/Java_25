import org.w3c.dom.ls.LSOutput;

class Base1{
    Base1(){
        System.out.println(" I am a constructor");
    }
         Base1(int x){
             System.out.println(" I am a overloaded constructor with the value of x as  :" + x);
         }
         // jab ye derived class se jaye ga tab yae pahle automatically khali wale ko pahle run karega !
     }
      class Derived1 extends Base1{
    Derived1(){
       // super(0);
        // agar mughe argument wala constructor run karana hai pahle to mae "super" ka use karunga!
        System.out.println("I am a derived class constructor");
    }
          Derived1(int x , int y){
        super(x);
              System.out.println(" I am a overloaded constructor with the value of y as  :" + y);
          }
      }

      class childOfDerived extends Derived1 {
          childOfDerived() {
              System.out.println("I am child of derived constructor");
          }



    childOfDerived( int x , int y , int z ) {
              super( x , y );
        System.out.println("I am an overload constructor of Derived with value of z as : " + z );
    }
    // just notice the hierchey of the execution of the constructor !
}

public class Cwh_46_constructor_in_inheritance {
    public static void main(String[] args) {
  //  Base1 b = new Base1();
   //  Derived1 d = new Derived1();
        // yaha hamne koi arguent nhi dia and super zero wala bhi commented hai so yae without argument
        // wala chunega
      //  Derived1 d = new Derived1( 14 , 9);

        // ab yae derived mae jaye ga and wha argumennt wla constructor ko lega and see the instruction
        // of super and then goes to base and print the super means with argument .




         // childOfDerived cd = new childOfDerived();

        childOfDerived cd = new childOfDerived( 12 ,  13 , 15 );

          // Explanation -------> hierarchy
  /* step 1 --> pahle yae child wale mae jaye ga and wha "x , y , z " wala dekhega but print karne se
     pahle wo
     Step 2 ---> Derived wale mae jaye ga with "super ( x , y ) " and phir usko bhi print karne se pahle
     Step 3 ---> base mae jaye ga with instruction 'SUPER X ' and x wale ko priority dega
     Step 4 --> At last wo base se print karnna start kar dega according to hiearchy
      and the instructed constructor is absent then it will throw an error.
   */











   // we did not make any constructor in derived class but  it use constructor of base class!
    // If we make a constructor  in base class and also in derived class then both will run but the
        // priority is of base class.

    }
}

