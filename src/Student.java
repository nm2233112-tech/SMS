import java.util.ArrayList;

public class Student {
    private int id;
    private String name;
    private String major;
    private ArrayList<Subject> subjects;
    // ====constructor====//
    public Student(int id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
        subjects = new ArrayList<>();
    }
    // ====getters====//

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getmajor() {
        return major;
    }

    // =====setters=====//
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setmajor(String major) {
        this.major = major;
    }
    //// ========add subject=========///

    public void addSubject(Subject s) {
        subjects.add(s);
        System.out.println("subject added successfully!");
    }

    //// ========remove subject============////

    public boolean removeSubject(String subjectName) {
        for (int i = 0; i < subjects.size(); i++) {
            if (subjects.get(i).getsubjectName().equalsIgnoreCase(subjectName)) {
                subjects.remove(i);
                return true;
            }
        }
        return false;
    }

    //// =======calculate GPA========///
    public double calculateGPA() {
        if (subjects.isEmpty())
            return 0.0;
        double total = 0;
        for (Subject s : subjects) {
            total += s.getGrade();
        }
        return total / subjects.size();
    }

    // =======display student info======///
    public void displayStudentInfo() {
        System.out.println("\n======student info=====")
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Major: " + major);
        System.out.println("Subjects:");

        if(subjects.isEmpty()){
            System.out.println("No subjects added.");
        }
        else{
            for (Subject s : subjects) {
            System.out.println(" " + s);
        }
    }
    String name = input.nextLine( ).trim( );

    if(name.isEmpty()){
        System.out.println("name cannot be empty");
        break;
    }

}
}
