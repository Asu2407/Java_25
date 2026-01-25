import java.io.*;

public class FileRename {
  public  static void main(String[] args) {
     File f = new File("C:\\Users\\Aashish Kumar\\Desktop\\LC.txt");
      File r = new File("C:\\Users\\Aashish Kumar\\Desktop\\aashish");
      if(f.exists()){
          // return true if it get copied!
          System.out.println(f.renameTo(r));
      }
      else{
          System.out.println("File doesn't exist....!");
      }
    }
}
