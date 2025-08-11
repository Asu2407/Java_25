      class MyMainemployee{
      private int id ;
      private String name;

      // for making constructor---->
      public MyMainemployee(){
              id = 45;
               name = "your- name-here";
           }

   // iske bade seter ki jarurat nhi padegi directy sout kar sakte hai!


           public MyMainemployee(String myName , int myId){
               id = myId;
               name = myName;
           }
           public MyMainemployee(String myName ){
               id = 0;
               name = myName;
           }


      // we can also give argument to the constructor illustrated above!

           public String getName(){return name;}
    public void setName(String n){name = n ;}     // this.name bhi same hi hai!}
    public void setId(int i){id = i ;}
    public int getId(){return id;}
    }

     public class Cwh_42_constructors {
    public static void main(String[] args) {
      //  MyMainemployee ash = new MyMainemployee("ProgrammmingWithHarry" , 69);
        MyMainemployee ash = new MyMainemployee();

        // agar blank rakh dia to u samagh jaye ga id = 45 wala run karna hai! we can also use the conceot of
        //overloading

    //    ash.setName("CodeWithHarry");
      //   ash.setId(69);
       // use sout to print it!
       // bar bar har property kae lia seter banyae gae nhi na isliye constructor  was introduced!

        System.out.println(ash.getId());
        System.out.println(ash.getName());

       // yaha to set hi nhi kia constructor automatically invoke  ho jata hai!
        // we learn constructor using overloading!

    }
}
