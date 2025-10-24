
      class Employee{
       int salary ;
       String name ;


       // Method
       public int getSalary(){
         return salary;
       }
       public String getName(){
           return name;

       }
       // SO here we use void bcs we don't want any thing back we only want to push a new name through setter!
       public void Setname(String n){
           name = n;
       }
    }

class Cellphone {
    public void ringing() {
        System.out.println("Ringing....");

    }
    public  void vibrating(){
        System.out.println("vibrating....");
    }
    public void callFriend(){
        System.out.println("calling mukul....");
    }
}


    class square{
    int side ;
    public int area() {
        return side * side;
    }    // Method
    public int perimeter(){
        return  4*side;
    }
    }


    class rectangle{
    int length;
    int breadth;
    public int area(){
        return length*breadth;
    }
    public int perimeter(){
        return 2*(length + breadth);
    }
    }


    class tommy{
      public void hit(){
          System.out.println("Hitting the enemy");
      }
        public void run(){
            System.out.println("Running from the enemy ");
        }
        public void fire(){
            System.out.println("Firing on the enemey !");
        }
    }
public class Cwh_39_ch8ps {
    public static void main(String[] args) {
        /*
        // problem 01
        Employee ash = new Employee();
        ash.setname("CodeWithHarry");
        System.out.println(ash.getName());
        ash.salary = 569;
        System.out.println(ash.getSalary());


        // problem 02
        Cellphone asus = new Cellphone();
        asus.callFriend();
        asus.vibrating();
        asus.ringing();

     */

        //problem 03

 /*   square sq = new square();
    sq.side = 69;
        System.out.println(sq.area());
        System.out.println(sq.perimeter());


      // problem 04

        rectangle req = new rectangle();
        req.length = 45;
        req.breadth = 55;
        System.out.println(req.area());
        System.out.println(req.perimeter());


      */

        // problem 05

        tommy player1 = new tommy();
        player1.fire();
        player1.hit();
        player1.run();



























    }
}
