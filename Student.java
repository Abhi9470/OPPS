
public class Student {
    public int id;
    public int age;
    public String name;
    public int nos;

    //Default Constructor

    public Student(){
        System.out.println("Student Default constructor called");
    }

    // parameterised constructor
    public Student (int id, int age,String name, int nos){
        System.out.println("Student parameterised ctor called");
        this.id = id;
        this.name = name;
        this.age = age;
        this.nos = nos;
    }

    // METHOD/BEHAVIORS
    public void sleep(){
        System.out.println(" sleeping");
    }
    public void bunk(){
        System.out.println(" bunking");
    }
    public void study(){
        System.out.println(" studing");
        
    }
}