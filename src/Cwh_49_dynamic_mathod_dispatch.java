
   class phone {
    public void on(){
        System.out.println("Turning on phone ...");
    }
       public void showTime (){
           System.out.println("time is 8 pm ! ");
       }
   }
class smartphone extends phone {
    public void music(){System.out.println("turk turk tu tararaaa!");
    }
    public void on (){System.out.println("Turning on smart phone .... ");
    }
}



public class Cwh_49_dynamic_mathod_dispatch {
  public static void main() {
     //  phone obj = new phone();    // allowed
   //    smartphone smobi = new smartphone();   // allowed
   //     obj.name();

      phone obj = new smartphone();   // Super class ka referance yae barabar ho sakta hai subclass kae object kae!
     // smartphone  obj = new phone();------> phone ko smart phone nhi kah sakte na but smartphone ko to phone kah sakte hai na !
         obj.showTime();
         obj.on();
       //yha hamne on likha mano aasasa ki hamne apne dost ko bola bhai jara phone dio and usko  on karna to actual mae
      // kya on hoga smartphone na isliye smartphone wala object run hoga
       // Run time polymorphism ka lia helpfull hoga.

      // obj.music(); is not allowed because super mae nhi hai per sub mae hai!
    }
}
   // Smartphone and phone kae logic se socho hamesa!
   //Note---> new likha hai to run time mae hi run hoga!