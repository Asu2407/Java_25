import java.io.*;

public class Exception_handling {
  public  static void main(String[] args) throws IOException {

          FileReader r = new FileReader("C:\\Users\\Aashish Kumar\\Desktop\\LC.txt");
          int i ;
          while((i = r.read())!= -1){
              System.out.print((char)i);
          }


    }



}
//try case give us the garantee that the program will terminate normally
// bcs it is written inside primary block!
//if we close file using throw IOException then there is no
// garantee that it will get closed