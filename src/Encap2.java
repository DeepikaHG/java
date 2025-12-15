class Enc {
    private String name = "deepika";
    private String clg = "nce";
    private String add="bng";
    private String rno="CE2025";

    public void setName(String name1) {
        name=name1;
    }
    public void setClg(String clg1) {
        clg=clg1;
    }
    public void setAdd(String add1) {
        add=add1;
    }
    public void setRno(String rno1) {
        rno=rno1;
    }
    public String getName(){
        return name;
    }
    public String getClg(){
        return clg;
    }
    public String getAdd(){
        return add;
    }
    public String getRno(){
        return rno;
    }
}
public class Encap2 {
    public static void main(String[] args) {
        Enc obj=new Enc();
        obj.setName("Deepika");
        obj.setClg("NCE");
        obj.setAdd("Banglore");
        obj.setRno("CS2023");
        System.out.println(obj.getName()+" "+obj.getClg()+" "+obj.getAdd()+" "+obj.getRno());
    }
}
