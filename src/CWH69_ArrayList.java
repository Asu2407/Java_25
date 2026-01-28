import java.util.ArrayList;

public class CWH69_ArrayList {
   public static void main(String[] args) {
       ArrayList<String> Name  = new ArrayList<>();
       // Name.add is used to add element in the array list!
       Name.add("Aashish");
       Name.add("Likhita");
       Name.add("sourav");
       System.out.println(Name);
       Name.add(0 ," sujal");
       System.out.println(Name);
       /*Name.add( 3 ,"Vansh");
       System.out.println(Name);
      //Name.remove(Index number ) is used to remove the element from the
       // particular position!
       Name.remove(2);
       //Likhita ko kon hata rha hai yaar chiii!
       System.out.println(Name);
       */

       // How to replace the element in the array
       // we use Name.set(index number , "Name after replace");
       // And we use Name.get to get that particular element that came after replacement

       Name.set(2 ," shivani");
       System.out.println(Name.get(2));
       // we use Name.clear to remove all the element from the array
       Name.clear();
       System.out.println(Name);

    }
}
