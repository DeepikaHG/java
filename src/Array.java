public class Array {
    public static void main(String[] args) {
        int array[]={1,2,3,2,1,2,1,2};

        //System.out.println([2]); // to print the 2 index value
        // array[1]=9; //to change the index

         //for(int i=0;i<5;i++){ // normal loop
         //   System.out.println(array[i]);}

            for(int i:array){  //for each loop used for array
                System.out.println(i);
            }
        }
    }