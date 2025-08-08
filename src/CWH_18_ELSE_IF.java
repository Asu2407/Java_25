public class CWH_18_ELSE_IF {
    public static void main(String[] args) {

       String var = "pragati";

        switch (var) {
            case "pragati" -> System.out.println("you are going to become an Adult ");
            case "tushar" -> System.out.println("you are going to get a job !");
            case "anupam" -> System.out.println("you are going to get retired !");
            default -> System.out.println("Enjoy your  life ! ");
// on clicking on switch advance it is replaced like above and there is no usee of break

            //  yaha break ka matab hai isko toro or bahar aa jao
        }
                    System.out.println("Thanks for using my java code ");

     //  agar break nhi dala to jab ak bhi case match ho gaya tab u sare case ko execute karr dega
        //  including the default













    /*
       int age;
        System.out.println("Enter your age ");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();



     if (age > 56){
            System.out.println("You are experienced");
        }
        else if (age >46){
            System.out.println("you are semi-experienced! ");
        } else if (age > 46) {
            System.out.println("you are semi-semi-experienced !");
        }
        else{
            System.out.println("you are not experienced");

        }


// It is called  else if else if  ladder inme se koi ak hi run hoga at a time

        if(age>2) {
            System.out.println("you are not a baby!");
        }
      */
















    }
}
