public class Pattern10 {
    public static void main(String[] args) {
        for(int i=4;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                if(i==4 || j==1 || i==j)
                {
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
