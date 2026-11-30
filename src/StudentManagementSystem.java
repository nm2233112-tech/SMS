import java.util.ArrayList;

public class StudentManagementSystem;{
    private ArrayList<Student> students;
    // ======constructor========//
    public StudentManagementSystem() {
        students = new ArrayList<>();
    }
    // ======add student=====//
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("student added successfully!");
    }
    /// ==========search student=======//
    public student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
    // =====add subject to student=======//
    public void addSubjectToStudent(int id, Subject subject) {
        Student student = searchStudent(id);
        if (student != null) {
            student.addSubject(subject);
        } else {
            System.out.println("student not found!");
        }
    }
    // =========display all students=========//
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student found");
            return;
        }
        System.out.println("\n ======Students=====");
        int count = 1;
        for (Student s : students) {
            System.out.println(count + " ." + s.getName());
            count++;
        }
    }
    // ==========remove student=====//
    public void removeSubjectFromStudent(
        int id , String subjectName ){
            Student st = searchStudent(id);
            if(st != null && st.removeSubject(subjectName))
        }
    public Student findHighestGPA() {
        if (students.isEmpty())
            return null;
        Student best = students.get(0);
        for (Student s : students) {
            if (s.calculateGPA() > best.calculateGPA())
                best = s;
        }
        return best;
    }
}