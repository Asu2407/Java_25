public class CWH_15_PS3 {
    public static void main(String[] args) {
       // problem 05

        System.out.println("\"Dear Aashish ,\n\t This java course is nice.\n\t Thanks\" ");

        //Question 3

        String name = "Aashish";
        System.out.println(name);

        System.out.println("\"Dear name , Thanks a lot \"  ");


        // question 1

      //  String letter = "COMPUTER";


     //   System.out.println(letter.toLowerCase());
        // yaha  string print ho gaya hai  lower case mae jab ki hamko string ko convert karna hai lower
       // case mae
        //so we use
        String name1 = "TONY STARK";
        name1 = name1.toLowerCase();
        System.out.println(name1);

        //QUESTION 2
         String text = " To    My    Friend  ";
         text = text.replace("  " , "_");
        System.out.println(text);
//    yaha hamlog string change nhi kar sakte hai as  string are immutable but hamloog variable ko
//    hi redefine kar rahe hai


       // Question 3
        String letter = "Dear <|name|> , Thanks a lot! ";
       letter =  letter.replace("<|name|>" , "aashish" );
        System.out.println(letter);

// we use <|name|> because it reduce the chance of accidental raplacement
        // koi string replace ho hi nhi sakta hamne bas jo uska variable(letter) tha usko change kar dia

        //question 4



        String myString = "This string contains  double and triple spaces";
        System.out.println(myString.indexOf("  "));
        System.out.println(myString.indexOf("   "));

        // is can else can also be use
















    }








}
