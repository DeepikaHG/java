public class
Pattern {   //important
    public static void main(String[] args) {
        for(int i=1;i<=4;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(" * ");  //if you give j instead of j it will print (1,12,123) if you give i instead of * it will print (1,22,333)
            }
            System.out.println();
        }
    }
}
