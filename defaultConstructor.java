

public class defaultConstructor {

    public static void main(String[] args) {
        // Student A = new Student();
        // A.id = 1;
        // A.name = "Abhishek Kumar";
        // A.age = 20;
        // A.nos = 4;

        // System.out.println(A.name);
        // System.out.println(A.id);
        // System.out.println(A.age);
        // System.out.println(A.nos);

        // A.bunk();
        // A.study();
        // A.sleep();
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