public class Revision_6 {
    public static class circle {
        //You can use the inner class without needing an object
// of the outer class for nested classes!
        int radius;

        public circle() {
            System.out.println("I am non-parameterised");
        }
    public circle(int a ){
         this.radius = a ;
         System.out.println("I am  parameterised");
    }
   // public int radius;
   public double area(){
       return Math.PI * this.radius * this.radius ;
   }
    }
    class Cylinder extends circle {

    }
    void Cylinder(int h){
        System.out.println("I am C.ylinder parameterised constructor!");
        this.height = h ;
    }
    public int height ;
  public static void main(String[] args) {

    }
}
