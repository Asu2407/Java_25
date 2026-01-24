import java.io.*;
public class fileWriter {
   public static void main(String[] args) {
       //We have to handle exception in file so we always use try catch
 try{
     FileWriter  f = new FileWriter("C:\\Users\\Aashish Kumar\\Desktop\\LC.txt");
     try{
         // If there is exception in write block than this try block will
         // handle and it is better than using only one!
         f.write("Java programming is the best language..!");

     }
     finally {
         // we use finally to insure weather the text got printed or
         //not but the file must close, connection must be close
         f.close();

     }
     System.out.println("Succesfully Data wrote in File");
 }
 catch(IOException i){
// i is the exception here !
     System.out.println(i);
       }
    }
}
