public class KLTN<T extends Student, V extends Person> implements Comparable<KLTN<T, V>> {
    private T student;
    private V supervisor;
    private String topicName;

    public KLTN(T student, V supervisor, String topicName) {
        this.student = student;
        this.supervisor = supervisor;
        this.topicName = topicName;
    }

    public String getTopicName() { return topicName; }

    @Override
    public int compareTo(KLTN<T, V> other) {
        return this.topicName.compareToIgnoreCase(other.topicName);
    }

    @Override
    public String toString() {
        return "Topic: " + topicName + "\n  " + student + "\n  " + supervisor + "\n";
    }
}
