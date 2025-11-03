import java.util.HashSet;
import java.util.TreeSet;

public class MyMainSet {
    public static void main(String[] args) {
        HashSet<Student> hashSet = new HashSet<>();

        Student student = new Student("Alice", 85);
        Student student1 = new Student("Ramesh", 78);
        Student student2 = new Student("Suresh", 90);
        Student student3 = new Student("Alice", 85);

        System.out.println("hashSet.add(student) = " + hashSet.add(student));
        hashSet.add(student1);
        hashSet.add(student2);
        System.out.println("hashSet.add(student3) = " + hashSet.add(student3));

        System.out.println(hashSet);
        for (Student student4 : hashSet) {
            System.out.print("student4 = " + student4 + " -> ");
            System.out.println("student4.hashCode() = " + student4.hashCode());

        }
        System.out.println("student3.hashCode() = " + student3.hashCode());

        TreeSet<Student> studentTreeSet = new TreeSet<>();
        System.out.println("studentTreeSet.add(student) = " + studentTreeSet.add(student));
        System.out.println("studentTreeSet.add(student1) = " + studentTreeSet.add(student1));
        studentTreeSet.add(student2);
        System.out.println("studentTreeSet = " + studentTreeSet);
        studentTreeSet.add(new Student("Aashish", 85));
        System.out.println("studentTreeSet = " + studentTreeSet);


    }
}
