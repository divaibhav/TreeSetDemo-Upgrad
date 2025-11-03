import java.util.Objects;

public class Student implements Comparable<Student>{
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Student student = (Student) object;
        return marks == student.marks && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, marks);
    }

    @Override
    public int compareTo(Student o) {
        int response = 0;
        response = o.marks - this.marks;
        if(response == 0){
            response = this.name.compareTo(o.name);
        }
        return response;
    }
}
