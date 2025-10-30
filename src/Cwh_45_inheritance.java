
      class Base{
    int x ;

          public void setX(int x) {
              System.out.println("I am in base and setting X now!");
              this.x = x;
          }

          public int getX() {
              return x;
          }
          public void printMe(){
              System.out.println("I am a constructor!");
          }
      }
    class  Derived extends Base{
    int y ;

        public void setY(int y) {
            this.y = y;
        }

        public int getY() {
            return y;

        }
    }
    // Ham derived kae andar copy paste nhi karte hai because if we have to change or add anything in the
     // derived then we have to make changes on everything! So we use the concept of inheritance!
      // Derived class jo hai wo base class se aa rhi hai ban kar yani ki Base jo hai wo derived ka pitajii hai!
      // Base kae andar jo bhi chiz hai wo yaha available ho jaye gi and we can add anything
      // If we change anything on base it get automatically changed in derived class.
public class Cwh_45_inheritance {
   public static void main(String[] args) {
      // creating an  object of base class !
       Base b = new Base();
       b.setX(4);
       System.out.println(b.getX());

       // creating an object of Derived class
       Derived m = new Derived();
       m.setY(69);
       System.out.println(m.getY());
       // we cannot acess y from base kyoki hai hi nhi!
    }
}

   // extend base kia hai to base ka sara masala hai hi or bhi extend kar skte hai or kitna access
      // kar sakte hai yae acsess modifier bataye gaa! jab tak public use kar rhe hai tab tak acessable hoaga!