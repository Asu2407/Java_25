
/*  interface Bicycle{
   int a = 45;
    void applyBrake(int decrement);
      void speedUp(int increment );

}

interface HornBicycle {

    void blowHornK3G();

    void blowHornmhn();
}

    // yae interface force kar rha hai jo bhi class Bicycle ko implement karegi uspar  ki in method ko implement kaaro!
    static class AvonCycle implements Bicycle , HornBicycle {
    // error aaye ga as isko abstract ghosit kar doo yae implement karo!
         void blowHorn() {
             System.out.println("pee pee poo poo .");
         }
       public void applyBrake(int decrement){
                System.out.println("Applying break ");
            }
         public void speedUp(int increment ) {
                System.out.println("Applying speedUP");
            }
            // Interface is always public !
           public  void blowHornK3G(){
               System.out.println("kabhi khusi kabhi gam  chuk chuk chukk  !");}



    }
        public void blowHornmhn(){
            System.out.println("main hoon naa pop pop pop ");
        }
        }






   public class cwh_54_interfaces {
    public static void main(String[] args) {
        AvonCycle ashish = new AvonCycle();
        ashish.applyBrake( 2 );
        // You can create properties in Interface !
        System.out.println(cycleAashish.a);
       cycleAashish.blowHornK3G();
        cycleAashish.blowHornmhn();
        // You can not modify  the properties in Interfaces as they are final
      //  cycleAashish.a = 69;
      //  System.out.println(cycleAashish.a);

    }
}
   // just like abstract interface also did not have object but it acts as a refarance !
   //  interface mae sare hi method abstract hai yni ki unhe kisi class ne  implement kara
// it means unki body bnanai hi banani hogi!

 */