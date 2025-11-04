/**
 *
 */
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Nguyen Van A", "SV001", "a@uet.edu.vn");
        Student s2 = new Student("Tran Thi B", "SV002", "b@uet.edu.vn");
        Student s3 = new Student("Le Van C", "SV003", "c@uet.edu.vn");

        Teacher t1 = new Teacher("Pham Van D", "GV01", "d@uet.edu.vn", "Dr");
        Advisor a1 = new Advisor("Doan Quang E", "e@company.com");

        ListSortable<KLTN<Student, Person>> list = new ListSortable<>();

        list.add(new KLTN<>(s1, t1, "AI in Automotive Systems"));
        list.add(new KLTN<>(s2, a1, "Blockchain in Supply Chain"));
        list.add(new KLTN<>(s3, t1, "Computer Vision for Robotics"));

        System.out.println("Danh sách khóa luận sau khi sắp xếp :");
        list.print();
    }
}