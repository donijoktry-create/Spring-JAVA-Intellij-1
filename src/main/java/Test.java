import com.example.Student;

public class Test {
    public static void main(String[] args){
        System.out.println("Hi i am running!!");

        System.out.println("-".repeat(40));
        Student s = new Student("Joktry", 1234, "Madhyamgram");
        System.out.println(s);

        System.out.println("-".repeat(40));

        Student s2 = new Student();
        s2.setName("Soma");
        s2.setPhone(3456);
        s2.setAddress("Laketown");
        System.out.println(s2);
        System.out.println("----------------------");

        System.out.println("Name:" + s.getName());
        System.out.println("Name:" + s.getPhone());
        System.out.println("Name:" + s.getAddress());

        System.out.println("Name:" + s2.getName());
        System.out.println("Name:" + s2.getPhone());
        System.out.println("Name:" + s2.getAddress());





    }
}

