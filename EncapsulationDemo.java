class Demo{
    private int age;
    private String name;
    public int getage(){
        return this.age;
    }
    public void setage(int age){
        this.age = age;
    }
    public String getname(){
        return this.name;
    }
    public void setname(String name){
        this.name = name;
    }
}
public class EncapsulationDemo{
    public static void main(String[]args){
        Demo d = new Demo();
        d.setage(21);
        d.setname("Mavyan");
        System.out.println(d.getname()+" : "+d.getage());
    }
}