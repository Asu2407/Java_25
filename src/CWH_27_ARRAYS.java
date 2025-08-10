public class CWH_27_ARRAYS {
    public static void main(String[] args) {

      //  int [] marks = {98 , 45 ,78 ,99,101};
    //    System.out.println(marks[0]);
    //    System.out.println(marks.length);

        // Floating array ---->



        //    float[] marks = {34.69f ,45.56f,78,8.9f,9.97f};

      //  System.out.println(marks[0]);

        //String array ----->

     //   String []  student = {"aashish ", "harry" , "tushar" ,"sudhakar" ,"anupam"};
      //  System.out.println(student[4]);

       //     System.out.println(student.length);




        //Displaying of an array(naive way)

        int [] marks = {98 , 45 ,78 ,99,101};
        System.out.println("printing using naive way");

           System.out.println(marks.length);
        System.out.println(marks[0]);
        System.out.println(marks[1]);

        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);



     // there are more simple way to display the array
        //Displaying the array (for loop)------>
        System.out.println("printing using for loop");
        for (int i = 0 ; i < marks.length; i++){
            System.out.println(marks[i]);
        }




        //   Quik quiz ---->>>>   Displaying the array using (array traversal) ----->  in reverse order
        System.out.println("printing using for loop in reverse opder ");
        for (int i = marks.length -1; i>=0; i-- ){
            System.out.println(i);
        }




        // Quik quiz: Displaing the array (for - each loop)
        // just a little bit easy but we cannot use condition on " i ".
        System.out.println("printing using for - each loop");
        for(int element: marks){
            System.out.println(element);
        }












    }
}
