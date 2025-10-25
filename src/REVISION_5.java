public class REVISION_5 {
    // Class ---->
   /* public static class Employee{
        int salary;
        String name;
        // We will make method of the class inside.

        public int getsalary(){
            return salary;
        }
        public String getname(){
           return name;
        }
        public void setname(String n ){
       name = n ;
        }


    }


     public  static class Rectangle{
        int length;
        int breadth ;
        int perimeter;
        public int area(){

            return length* breadth;
        }
    public int perimeter(){
            return 2*(length + breadth);
    }


     }
*/

   public static  class Cylinder {
       int radius;
       int height;
       public Cylinder(int r , int h) {
           radius = r;
           height = h;
       }
      /* public void setradius(int n) {
           this.radius = n ;
       }

       public int getradius() {
           return radius;
       }

       public void setheight(int n) {
          this.height =  n; // Assign n to the instance
       }

       public int getheight() {
           return height;
       }
       // We have to create method to calculate the surface area!

       public double SArea(){
           return 2 * Math.PI * radius * height ;
       }

       public double volume(){
           return Math.PI * radius*  radius * height ;

       */




       }
       public static class Rectangle{
   int length;
   int breadth;
   public Rectangle(int l , int b){
       l = length;  // Declare length and bradth first!
       b = breadth ;
   }
   public int area() {
       return length * breadth ;
   }
   }
    public static void main(String[] args) {

        //  Employee obj1 = new Employee();
       /*
       obj1.salary = 555 ;
        System.out.println(obj1.getsalary());

    obj1.name = "Aashish";
       System.out.println(obj1.getname());
         obj1.setname("Xujal");
        System.out.println(obj1.getname());

       Rectangle  req = new Rectangle();
       req.length = 55;
      req.breadth = 45;
        System.out.println(req.area());
        System.out.println(req.perimeter());
        */
      // Cylinder obj1 = new Cylinder( 5 , 9);
        //obj1.setradius(4);
      // obj1.setheight(15);
       // System.out.println("The radius is : " + obj1.getradius());
      //  System.out.println("The height is : " + obj1.getheight());
       // System.out.println("The surface area  is : " + obj1.SArea());
    Rectangle obj2 = new Rectangle( 5 , 8 );
        System.out.println(obj2.area());
    }
}
