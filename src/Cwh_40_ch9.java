

  class Myemployee{
   private int id ;
    private String name;



    public String getName(){
    return name;
    }
    public void setName(String n){
       name = n ;     // this.name bhi same hi hai!
    }
    public void setId(int i){
        id = i ;
    }
    public int getId(){
        return id;
    }

  }


      // setter dont return anything getter return things!

      // hamne private kar dia tha int id and   String name ko jiski wagah se hamlog ko getter and
  // setter banana para

    public class Cwh_40_ch9 {
    public static void main(String[] args) {
       Myemployee ash = new Myemployee();
      // ash.id = 45;
       //  ash.name = "BhagJaBsdk";  ------> throw an error due to private acess modifier!
       ash.setName("CodeWithHarry");
        System.out.println(ash.getName());
        ash.setId(69);
        System.out.println(ash.getId());
    }
}
