       class circle{
    circle (){
        System.out.println("I am circle Non-parameterised constructor");
    }
    circle(int a ){
        System.out.println("I am circle PARAMETERISED CONSTRUCTOR");
        this.radius = a ;
    }
    public int radius ;
    public double area (){
        return Math.PI*this.radius*this.radius;
    }
       }
   class Cylinder extends circle{
    public int height ;
    Cylinder(int r , int h ){
       // super(r);
        System.out.println("I am cylinder parameterised constructor ");
        this.height = h;
    }
    public int height2 ;
    public double volume(){
        return Math.PI*this.radius*this.radius*this.height;
    }
   }


      public class Cwh_52_ch10ps {
       public static void main() {

       // problem 01
        Cylinder obj = new Cylinder(12 , 4 );
        // we will make a constructor for circle first
           circle obj2 = new circle(56);

        //



    }
}
