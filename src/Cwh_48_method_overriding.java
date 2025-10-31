import java.sql.SQLOutput;

class A{
    public int a ;
     public int ash (){
         return 69;

     }
     public void meth2 (){
         System.out.println("i am method 2  of class A");
     }
   }


  class B extends A{
    // Method overriding
      @Override
      // agar parent mae change kar dete hai to yae symbol error produce  karega!
      public void meth2 (){
          System.out.println("i am method 2  of class B");
      }
      public void meth3 (){
          System.out.println("i am method 3  of class B");
      }
      // method overloading mae ak hi class mae 2 method  hai nam sam hai per parameter alag hai!
      // jabki oerriding mae ak method kae uper hi dusras method use kar rhe hai
  }
   public class Cwh_48_method_overriding {
  public  static void main() {
      A a = new A() ;
      a.meth2();

      B b = new B();
        b.meth2();
// B is the extension of A so we can use meth2
    }
}
