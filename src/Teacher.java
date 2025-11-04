public class Teacher extends Person{
    private String id;
    private String title;

    /**
     *
     * @param fullname
     * @param id
     * @param email
     * @param title
     */
    public Teacher(String fullname, String id, String email, String title) {
        super(fullname, email);
        this.id = id;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Teacher: " + title + " " + fullname + " [ID=" + id + ", email=" + email + "]";
    }
}
