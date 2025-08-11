public class Cwh_28_multi_dim_arrays {

    public static void main(String[] args) {

     int [] marks; // A 1-D  Arrays
     int [][] flats ; // A 2-D Arrays
        flats = new int [2][3];     // here flats have 2 row and  3 coloumn !
        flats [0][0] = 101;           // Making of  a 2-D array

        flats [0][1] = 102;
        flats [0][2] = 103;
        flats [1][0] = 201;
        flats [1][1] = 202;
        flats [1][2] = 203;

        //Displaying  the 2-D array using for loop
        System.out.println("printing a 2-D arrray using for loop");
        for (int i = 0 ; i < flats.length ; i++) {               // print the no of row in the array!
            for (int j = 0; j < flats[i].length; j++) {     // print the specific no of coloumn in a specific row!
                System.out.print(flats[i][j]);
                System.out.println("      ");
            }

            System.out.println("     ");
        }








    }
}
