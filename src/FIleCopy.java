import java.io.*;
public class FIleCopy {
 public static void main(String[] args) throws IOException{
  // kisi bhi file kae data ko read karne ka lia hamlog FileInputStream ka use karte hai!
  FileInputStream r = new FileInputStream("C:\\Users\\Aashish Kumar\\Desktop\\aashish");
     FileOutputStream w = new FileOutputStream("C:\\Users\\Aashish Kumar\\Desktop\\vansh");
  //FIleInputStream is only used to read the file but FileOutputStream is used to write and create the file!
     int i;
     while((i = r.read()) != -1){
         w.write((char)i);
     }
     System.out.println("Data copied successfully..!");
 }
}
