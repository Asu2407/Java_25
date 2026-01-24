import java.io.*;

public class fileReader {
    public static void main(String[] args) {
       try{
           FileReader r = new FileReader("C:\\Users\\Aashish Kumar\\Desktop\\LC.txt");
           // we have made seprate try block so we can use finally!
           try{
               int i ;
               // read will read the data character
               // by char and it will return int
               while((i = r.read() )!= -1){
                   System.out.print((char)i);

               }
           }
  //Agar koi exception aa bhi jaye to file close ho jaye
           finally {
               r.close();
               System.out.println("file closed");
           }
       }
       catch (IOException e){
 //IOEXCEPTION hi occur hota hai during compilation !
           System.out.println("Exception handled...!");
        }
    }
}
//readline method se sare data koe ak line mae read kar
// sakte hai!