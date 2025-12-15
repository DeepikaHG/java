class employee{
    String emp_name="Deepika";
    int emp_salary=50000;
    int emp_id=20254856;
}
class department{
    String dep_name="Developer";
    int dep_id=1052355;
}
public class Assignment2 {
    public static void main(String[] args) {
        employee obj=new employee();
        department obj1=new department();
        System.out.println("Employee-"+obj.emp_name+" "+"Salary-"+obj.emp_salary+" "+"emp_id-"+obj.emp_id);
        System.out.println("Department-"+obj1.dep_name+" "+"Dep_id-"+obj1.dep_id);
    }
}
