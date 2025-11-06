
abstract class parent2{
    public parent2(){
        System.out.println("Mai base 2 ka constructor hoon");
    }
    public void sayHello(){
        System.out.println("Hello!");

     }
     abstract public void greet1 ();// abstract method
    abstract public void greet2();
}
      // Agr abstract method banaya to abstract class bhi banana parega!

   class Child2 extends parent2{
    @Override
    public void greet1(){
        System.out.println("Good morning");
    }
  @Override
    public void greet2(){
        System.out.println("Good afternoon");
    }
  //kya bina override ka bhi bna sakte hai

     abstract class child3 extends parent2{
        public void th(){
            System.out.println("I am good ");
        }
          // Abstract ak aise class hai jiski sahiyta leke or class bne gi !
       }
   }

public class cwh_53_abstract {
  public  static void main() {
           Child2 c = new Child2();   // yae  kar sakte hai because child ak actual class hai
             // Parent2 p = new Parent2();  -----   error
      // nhi kar sakte kyo ki yae ak actual class hai hi nhi yae
      // ak abstract class hai




         // class3 m == new class3();----- error!
    }
}




















// Abstract class ak asi class hai jiska object ban hi nhi sakta kyo ki wo ak jaria hai dusre clsses ka lia ak
// class banane ka !
    // standard yani abstract class ka use karke ak actual/concrete  class bana lo sare mathods ka use kar kae!