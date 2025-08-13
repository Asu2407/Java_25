

    class Cylinder{
        private int radius;
        private int height;


        public Cylinder(int height, int radius) {
            this.height = height;
            this.radius = radius;
        }

        public int getRadius() {
            return radius;
        }

        public void setRadius(int radius) {
            this.radius = radius;
        }

        public int getHeight() {
            return height;
        }

        public void setHeight(int height) {
            this.height = height;
        }
        public float surfaceArea(){
            return (float) (2* Math.PI*radius + 2*3.14*radius*height);
        }
        public float volume(){
            return (float) ( Math.PI*radius*radius*height);
        }

    }
     class rectangle {
         private int length;
         private int breadth;

         public rectangle() {
             this.length = 4;
             this.breadth = 5;
         }

         public rectangle(int length, int breadth) {
             this.length = length;
             this.breadth = breadth;
         }
     }
      // for intelize idea we need not to type getter and setter we just go to code section and click on getter and setter!
    // and we only need to make object of cylinder class object!

    public class Cwh_44_ps09 {
    public static void main(String[] args) {

        // Problem 01
        //   Cylinder myCylinder = new Cylinder(12 , 45);
           // yaha hamne constructor ka use kia hai jis wagah se getter setter ki jarurat nhi hai so commented hai

      //  myCylinder.setHeight(22);
     //   int h = myCylinder.getHeight();
       // System.out.println(h);

       // myCylinder.setRadius(90);
       // System.out.println(myCylinder.getRadius());


                // problem 02

       // System.out.println(myCylinder.surfaceArea());
       // System.out.println(myCylinder.volume());

         // if you want exact value of pi then use "Math.PI".



           // problem 03
        // constructor kae lia bhi same trick use kar sakte hai!
       // it will get automatically generated

       // problem 04





    }
}

    void main() {
    }
