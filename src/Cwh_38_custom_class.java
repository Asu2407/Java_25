public class Cwh_38_custom_class {

    static class Employee1{
        int id;
        int salary;
        String name;
        public void printDetail(){
            System.out.println("My id is " + id);
            System.out.println("And my name is " + name);
        }

        public int getSalary() {
            return salary;
        }
    }

    // abhi kae lia yad rakho ak java class mae ak public class hoti hai
    public static void main(String[] args) {

        System.out.println("This is our custom class");
        Employee1 harry =  new Employee1();     //     Instantiating a new Employee Object

        Employee1 aashish =  new Employee1();

        // ------>   Setting attributes for harry
         harry.id = 12 ;
         harry.salary = 34;
         harry.name = "codeWithHarry";


        // Setting attributes for aashish
         aashish.id = 69;
         aashish.salary= 78;
         aashish.name = "Aashish Mishra";

         // ------->     Printing the attributes
        // After making employee object(harry ) we wnt that ki bar bar hame detail nhi likhne pare
        // isliye we will use 
        harry.printDetail();      // Do  not use 's'!

        aashish.printDetail();
        int salary= aashish.getSalary();
        System.out.println( "The salary is:"  + salary );
      //  System.out.println(harry.name);
      //  System.out.println(harry.id);











    }
}
