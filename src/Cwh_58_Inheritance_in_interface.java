    interface sampleInterface{
    void meth1();
    void meth2();

    }

interface childSampleInterface extends sampleInterface{
    void meth1();
    void meth2();
    void meth3();
    void meth4();
}
   // So to follow DRY in oops the inheritance  is developed in interface !
    // AK interface ko extend kar kae class nhi bana sakte ak class mae interface ko implement kar sakte hai .

       class MySampleClass implements childSampleInterface{
   public void meth3(){
       System.out.println("meth3");
   }
   public void meth4(){
       System.out.println("meth4");
   }
           public void meth1(){
               System.out.println("meth1");
           }
           public void meth2(){
               System.out.println("meth2");
           }
       }

   public class Cwh_58_Inheritance_in_interface {
   public static void main(String[] args) {
        MySampleClass obj  = new MySampleClass();
        obj.meth1();
        obj.meth2();
        obj.meth3();
        obj.meth4();
    }
}
