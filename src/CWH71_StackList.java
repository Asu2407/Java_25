import java.util.Stack;

public class CWH71_StackList {
   public static void main(String[] args) {
       // no need to mention type again !



       Stack<String> Name = new Stack<>();
       Name.push("Aashish");
       Name.push("sujal");
       Name.push("vansh");
       System.out.println(Name);
       Name.pop();
       System.out.println(Name);
       //Stack is used to perform LIFO operation as it remove the last element entered in the list !
       // push and pop are used in stack only in arr we use add and clear!

    }
}
