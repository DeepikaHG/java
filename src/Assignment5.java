class n{
    public void intrest(int p, int r){
        System.out.println("PR is:"+p*r/100);
    }
    public void intrest(int p,int r,int t){
        System.out.println("PRT:"+p*t*r/10);
    }
}
public class Assignment5 {
    public static void main(String[] args) {
        n obj=new n();
        obj.intrest(40,56);
        obj.intrest(500,8,6);

    }
}
