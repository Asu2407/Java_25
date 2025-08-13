
   class EkClass {
       int a;

       public int getA() {
           return a;
       }

       EkClass(int a ){
          this.a = a  ;  // agar this hta dia to 0 dega as it get confused !
      }
       public int returnone() {
           return 1;
       }
   }
      class DoClass extends EkClass{
         DoClass(int c ){
             super(c);
             System.out.println("Mai ak constructor hoon ");
         }
      }

public class Cwh_47_this_super {
  public  static void main() {

        EkClass e = new EkClass( 69 );
        DoClass d = new DoClass( 5 );
      System.out.println(e.getA());
    }
}
