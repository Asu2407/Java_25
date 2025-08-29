
interface Camera {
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

interface Wifi {
    String[] getNetworks();   // string array return type
    void connectToNetwork(String network);
}

class MyCellphone {
    void callNumber(int phoneNumber){
        System.out.println("Calling " + phoneNumber);
    }
    void pickCall(){
        System.out.println("Connecting");
    }
}


class MySmartPhone extends MyCellphone implements Wifi, Camera {
    public void takeSnap(){
        System.out.println("Taking snap");
    }
    public void recordVideo(){
        System.out.println("Taking video");

    }
   // public  void record4kvideo(){     // here i have override the method
 //       System.out.println("Taking snap and recording in 4k...");
 //   }
    public String[] getNetworks() {
        System.out.println("Getting list of networks!");
        String[] networkList = {"harry", "aashish", "pragati"};
        return networkList;
    }
    public void connectToNetwork(String network){
        System.out.println("Connecting to " + network);
    }
}

public class cwh_57_default_method {
    public static void main(String[] args) {
        MySmartPhone ms = new MySmartPhone();
        ms.callNumber(12345);
        ms.takeSnap();
        String[] networks = ms.getNetworks();
        for(String net : networks){
            System.out.println(net);
        }
        ms.connectToNetwork("pragati");
        ms.record4kvideo();
    }
}

