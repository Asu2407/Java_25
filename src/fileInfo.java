import java.io.*;

public class fileInfo {
   public static void main(String[] args) {
        File f = new File("C:\\Users\\Aashish Kumar\\Desktop\\LC.txt");
        // we will see how to print how to print info and see
       // on the output screen
       // File available hai ya nhi!
       if(f.exists()){
           System.out.println("File Name: " + f.getName());
           System.out.println("File Location: " + f.getAbsoluteFile());
           //we can write data or not!
           System.out.println("File Writable: " + f.canWrite());
           System.out.println("File Read: " + f.canRead());
           System.out.println("File size: " + f.length());
           // we want that the file will get deleted after info
           System.out.println("File removed: " + f.delete());

       }
       else{
           System.out.println("File doesn't exist");
       }
    }
}
