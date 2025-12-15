class java2 {
    public int area(int s)
    {

        return s*s;
    }
    public int area(int l ,int b){

        return l*b;
    }
    public double area(double r){
        return 3.14*r*r;
    }
}
public class Methodoverload2 {
    public static void main(String[] args) {
        java2 obj=new java2();
        System.out.println("Area of square:"+obj.area(5));
        System.out.println("Area of rectangle:"+obj.area(5,6));
        System.out.println("Area of circle:"+obj.area(5));

    }
}
