import java.sql.SQLOutput;
import java.util.LinkedList;

public class Cwh70_LinkedList {
    public static void main(String[] args) {
        //Linked list store element in doubly LinkList form!
        LinkedList<String> Name = new LinkedList<>();
        Name.add("sujal");
        Name.add("Vansh");
        Name.add("Sourav");
        System.out.println(Name);
        Name.addFirst("Tushar");
        System.out.println(Name);
        // For removing the element we use Name.remove() and it's nature is to remove the element from the beginning!
        //Name.remove();
       // System.out.println(Name);
        Name.remove(2 );
        // we have to use Name.removeFirst or Name.removeLast to remove or add first and last element in an array!

     //   System.out.println(Name);
        //Instead of using sout we have to use for each loop for the function that hold multiple value!
     for(String str : Name){
         System.out.println(str);

     }
    }
}
