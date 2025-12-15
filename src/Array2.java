public class Array2 {
    public static void main(String[] args) {
        int array[]={4,2,9,12,3,1};
        int large=array[0]; //assume first 0 index is greatest
        for(int i=1;i< array.length;i++){
            if(array[i]>large) //(array[i]<small) for find smallest number
            {
                large=array[i];
            }
        }
        System.out.println(large);
    }
}
