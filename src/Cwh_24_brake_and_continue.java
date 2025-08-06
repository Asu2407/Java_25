public class Cwh_24_brake_and_continue {

    public static void main(String[] args) {

        // Break and continue using loops
     /*   for(int i = 0; i<50; i++){
            System.out.println(i);
            System.out.println("Java is great");
            if (i ==2){
                System.out.println("ending the loop");
                break;
            }
        }
   // i=2 pae check karne kae bade usne break dekha and irrespective of condn it will break the loop


        System.out.println("loop ends here");
*/

    /*    int i = 0 ;
         while (i<5){
             System.out.println(i);
             System.out.println("java is great");
             if (i==2){
                 System.out.println("Ending the loop");

                 break;
             }
             i++;
         }
        System.out.println("loops ends here");

*/




       /* int i = 0 ;
        do  {
            System.out.println(i);
            System.out.println("java is great");
            if (i==2){
                System.out.println("Ending the loop");

                break;
            }
            i++;

        }while(i<5);
        System.out.println("loops ends here");
*/
// using continue



        for(int i = 0; i<50; i++){

            if (i ==2){
                System.out.println("ending the loop");
                continue;
            }
            System.out.println(i);
            System.out.println("Java is great");
        }
     // continue is use to immidiately next alteration  leaving the further instruction fot that no.


   int i  = 0;
        do  {
            i++;

            if (i==2){
                System.out.println("Ending the loop");

                continue;
            }
            System.out.println(i);
            System.out.println("java is great");

        }while(i<5);
        System.out.println("loops ends here");

// I  JAB 2 HOGA THEN IT WILL SKIP THE ALTERATION AND 5 ISLIYE RUN HUA KYOKI I++ THA

    }
}
    // using continue


