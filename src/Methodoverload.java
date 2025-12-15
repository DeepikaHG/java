class java1{
    public void add(int a,int b){

        System.out.println(a+b);
    }
    public void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
}
public class Methodoverload {
    public static void main(String[] args) {
        java1 obj=new java1();
        obj.add(4,5);  //it takes 1st method
        obj.add(5,6,5); //it takes second method
    }
}
