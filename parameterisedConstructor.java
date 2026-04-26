public class parameterisedConstructor {
    public static void main(String[] args) {
        Student B = new Student(1,21,"Abhishek",4);
    
        System.out.println(B.name);
        System.out.println(B.id);
        System.out.println(B.age);
        System.out.println(B.nos);

        B.bunk();
        B.sleep();
        B.study();
    }
    
    

}
