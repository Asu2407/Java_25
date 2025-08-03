package CWH_14_STRINGMETHD;

import java.sql.SQLOutput;

public class JAVA {
    public static void main(String[] args) {
        String name = "Aashish";
      //  System.out.println(name);
        int value = name.length();
       // System.out.println(value);

    // insteed of name we can write samething else if it is not a key word
     //   String lstring = name.toLowerCase();
     //   System.out.println(lstring);

      //  String ustring = name.toUpperCase();
     //   System.out.println(ustring);



    //  String   nonTrimmedstring = "        Aashish     ";
    //    System.out.println(nonTrimmedstring);



       // String trimmedstring = nonTrimmedstring.trim();

      //  System.out.println(nonTrimmedstring.trim());


      //  System.out.println(name.substring(5));
        //substring ka matalb  ak nayi string return karo jo ki index no 5 se last tak jaa rhi hai soo "sh"


  //      System.out.println(name.substring(2,7));

        //yaha last wala  ko add nhi karta hai agar last wala chaiye too 8th tak jaooo


    //    System.out.println(name.replace('A' , 's'));

     //   System.out.println(name.replace("sh" , "Dns"));

        // jaha jaha hai waha wha replace ho jaa rha hai

      //  System.out.println(name.startsWith("aas"));

      //  System.out.println(name.endsWith("ish"));

     //   System.out.println(name.charAt(5));
        // Aashish here A is 0

 //   String modifiedname  =  "harryrry";
       // System.out.println(modifiedname.indexOf("sh"));
      //  jase sh yaha hai hi nhi so -1 dega

        // jo pahle aa rhi hai wo return ho jaye gii
     //   System.out.println(modifiedname.indexOf("rry" , 4));
//index no 5 se milega agar hamne bola ha  4 index kae bade se khojna start kia hai
//
  //       System.out.println(modifiedname.lastIndexOf("rry" , 4));
// last se dekh kae result dega last index wala

// yaha hamne 4 usko last index ka limit de dia hai and remember 4 is being counted from starting


     //   System.out.println(name.equals("Aashish"));

        // ya bata rha hai string length equal hai ya nhi but it is case sensetive hai

        // agar ham chahte hai case sensetive na rhe then use
    //    System.out.println(name.equalsIgnoreCase("aashish"));


        System.out.println(" \" I am escape sequence \" double quote " );

//agar do doble qoat chIYE tab apko \" ka use karna hoga nhi to ye confused ho jaye ga
        //  agar apko \ bhi chiye to \\ ka use karna hoga tab jake Ak \ aayee ga










    }










}
