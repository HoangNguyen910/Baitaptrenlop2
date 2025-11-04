public class Student extends Person{
    private String id;

    public Student(String fullname, String id, String email) {
        super(fullname, email);
        this.id = id;
    }

    public String getId() { return id; }

    @Override
    public String toString() {
        return "Student: " + fullname + " [ID=" + id + ", email=" + email + "]";
    }
}
