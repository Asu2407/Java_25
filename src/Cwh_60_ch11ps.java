
// problem 1
abstract class Pen{
    abstract void write();
    abstract void refill();

}
// problem2
   class FountainPen extends Pen{
    void write(){
        System.out.println("write");
    }
    void refill(){
        System.out.println("Refill");
    }
        void changeNib(){
            System.out.println("Changing the nib ");
        }
}
   // problem 3
class Monkey{
    void jump(){
        System.out.println("jumping....");
       }

    void bite(){
        System.out.println("bitting....");
    }

   }
   interface basicAnimal{
    void eat();
    void sleep();
   }
   class Human extends Monkey implements  basicAnimal{
    void speak(){
        System.out.println("hello sir!");
    }
    public void eat(){
        System.out.println("Eating");
    }
    public void sleep(){
        System.out.println("sleeping");
    }
   }
public class Cwh_60_ch11ps {
   public static void main(String[] args) {
       // Q1 + Q2
    FountainPen pen = new FountainPen();
    pen.changeNib();
    // Q3
       Human harry = new Human();
       harry.sleep();
       // Q5
       Monkey  m1 = new Human();
     //  m1.speak();---->can not use speak method because the referance is monkey
      // which does not  have speaks method
       basicAnimal lovish  = new Human();
      // lovish.speak(); --->error
       lovish.eat();
       lovish.sleep();
    }
}
