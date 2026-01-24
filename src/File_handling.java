
import java.io.*;
public class File_handling {
    public static void main(String[] args) {
 // we will copy the file location replacce it with desktop and filename!
     File f =new File("C:\\Users\\Aashish Kumar\\Desktop\\LC.txt");

  //check whether the file is present or not!
  // we are using if else statemen
        // If it is showing an error it's bcs we have given IO exception
        //agar file nhi bna yae us location pae nhi hai ..
     try {
         if (f.createNewFile()) {
             System.out.println("File Successfully created!");
         } else {
             // manlo file desktop location pae same name se available hai!
             System.out.println("File already exist...!");
         }
     }
     catch(IOException i){
         System.out.println("Exception handled...!");
        }
    }


    }

//1. We can use try catch if any exceptions occurs at try block the
// catch block will solve it. Put all the program in the try block
// and it will run the program any how !
//After doing that a file is created on the desktop!