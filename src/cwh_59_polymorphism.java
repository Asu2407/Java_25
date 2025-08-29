
      interface Camera2 {
          void takeSnap();
          void recordVideo();
          private void greet(){
              System.out.println("Good Morning");
          }
          //we cannot use private method directly so we will use it with default to print it !
          //  void record4kvideo(); -----> this will throw an error because we can not modify an interface!
          default void record4kvideo(){
              // so we use default so that we can modify
              greet();
              System.out.println("Recording in 4k .... ");
          }
      }

      interface Wifi2 {
          String[] getNetworks();   // string array return type
          void connectToNetwork(String network);
      }

      class MyCellphone2 {
          void callNumber(int phoneNumber){
              System.out.println("Calling " + phoneNumber);
          }
          void pickCall(){
              System.out.println("Connecting");
          }
      }


      class MySmartPhone2 extends MyCellphone2 implements Camera2 , Wifi2{
          public void takeSnap() {
              System.out.println("Taking snap");
          }

          public void recordVideo() {
              System.out.println("Taking video");

          }
          public String[] getNetworks() {
              System.out.println("Getting list of networks!");
              String[] networkList = {"harry", "aashish", "pragati"};
              return networkList;
          }
          public void connectToNetwork(String network){
              System.out.println("Connecting to " + network);
          }
          public void sampleMeth(){
              System.out.println("meth");
          }
      }
          public class cwh_59_polymorphism {
              public  static void main(String[] args) {

                  Camera2 cam2 = new MySmartPhone2();
                  cam2.record4kvideo();
                  // This is a smartphone but use it as a camera!
                  // JAB hamlog smartphone ko camera ki tarah use karte hai to baki feature ka
                  // use nhi kar sakte. yaha ham ne camera2 ko referance lia hai



                //  cam2.getNetworks();  ----->not allowed!
                  // cam2.sampleMeth();   ------>not allowed !



                   MySmartPhone2 s = new MySmartPhone2();
                   s.sampleMeth();
                   s.recordVideo();
                   s.getNetworks();
                   s.callNumber( 911);
          }
      }



