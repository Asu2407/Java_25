
    class C1{
    public int x = 5;
    protected int y = 45 ;
    int z = 6;
    private int a = 78;
    public void meth1(){
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(a);
    }
    }

public class cwh_66_access_modifier {
   public static void main(String[] args) {
       C1  c = new C1();
      // c.meth1();
   // same class ka andar koi bhi modifier use kar sakte hai!
       System.out.println(c.x);
       System.out.println(c.y);
       System.out.println(c.z);
       //System.out.println(c.a);
       // so we cannot access private in same packages !
    // world matalb jo class , same packages and diff packages with
       // inherited subclass teno mae nhi hai!

    }
}
