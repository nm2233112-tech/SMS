import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentManagementSystem system= new StudentManagementSystem();
        int choice;
        do{
            System.out.println("\n =====Student management System====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Subject to Student");
            System.out.println("3.Display Student Information");
            System.out.println("4. Calculate student GPA");
            System.out.println("5. Display All Student");xz
            System.out.println("6. Exit");
            System.out.println("Enter your choice:");
            choice=input.nextInt();

            switch (choice) {
                //======add student====//
                case 1:
                    System.out.println("Enter Student ID:");
                    int id= input.nextInt();
                    input.nextLine();
                    System.out.println("Enter Name:");
                    String name = input.nextLine();
                    
                    System.out.println("Enter major:");
                    String major = input.nextLine();
                    Student student=new Student( id , name, major);
                    system.addStudent(student);

                    break;
                case 2:
                    System.out.println("Enter student id:");
                    int sid=input.nextInt();
                    System.out.println("enter subject name:");
                    String subName=input.nextLine();
                    System.out.println("enter cridet hours:");
                    int cridet=input.nextInt();
                    System.out.println("enter grade:");
                    double grade=input.nextDouble();
                    if(grade >=0 && grade <=100){
                        Subject subject= new Subject(subName, cridet ,grade);
                        system.addSubjectToStudent(sid ,subject);
                    }
                    else{
                        System.out.println("invalid grade");
                    }
                    break;
                case 3:
                    System.out.println("enter student id:");
                    int did=input.nextInt();
                    Student found= system.searchStudent(did);
                    
                    if(found != null){
                        found.displayStudentInfo();
                    }
                    else{
                        System.out.println("student not found");
                    }
                    break;
                case 4:
                    System.out.println("enter student id:");
                    int gid=input.nextInt();
                    student g = system.searchStudent(gid);

                    if (g != null) {
                        System.out.println("gpa=" g.calculateGPA());
                    }
                    else{
                        System.err.println("student not found!");
                    }
                    break;
                case 5:
                    system.displayAllStudents();
                    break;
                case 6:
                    System.out.println("enter student ID:");
                    int rid = input.nextInt();
                    if (system.removeStudent(rid))
                    System.out.println("student removed");
                    else
                        System.out.println("student not found");
                    break;
                case 7:
                    System.out.println("enter student id");
                    int rsid=input.nextInt();
                    input.nextLine();
                    System.out.println("subject name");
                    String subName=input.nextLine();
                    system.removeSubjectFromStudent(rsid, subName);
                    break;
                case 8:
                    Student top=system.findHighestGPA();
                    if (top != null){
                        System.out.println("top student" + top.getName());
                        System.out.println("gpa:"+ top.calculateGPA());
                        top.displayStudentInfo();
                    }
                    else
                        System.out.println("no students in system.");
                    break;
                case 9:
                    System.out.println("GOOD BYE!");
                    break;
                default:
                    System.out.println("invalid choice!");

            }
        }
        while (choice!=9);
        input.close();

            
        // Student 1
        Student ahmed = new Student(101, "Ahmed Ali", "Computer Science");
        ahmed.addSubject(new Subject("Java", 3, 90));
        ahmed.addSubject(new Subject("Database", 3, 80));
        ahmed.addSubject(new Subject("Data Structures", 4, 95));
        ahmed.displayStudentInfo();
        System.out.println("GPA = " + ahmed.calculateGPA());
        System.out.println();
        // Student 2
        Student mariam = new Student(102, "Mariam Hassan", "Information Technology");
        mariam.addSubject(new Subject("Networks", 3, 88));
        mariam.addSubject(new Subject("Operating Systems", 4, 76));
        mariam.addSubject(new Subject("AI", 2, 91));
        mariam.displayStudentInfo();
        System.out.println("GPA = " + mariam.calculateGPA());
        System.out.println();
        // Student 3
        Student youssef = new Student(103, "Youssef Ibrahim", "Software Engineering");
        youssef.addSubject(new Subject("Web Development", 3, 85));
        youssef.addSubject(new Subject("Mobile Apps", 3, 82));
        youssef.addSubject(new Subject("Cyber Security", 4, 89));
        youssef.displayStudentInfo();
        System.out.println("GPA = " + youssef.calculateGPA());
        System.out.println();
        // Challenge: Sara Mohamed
        Student sara = new Student(201, "Sara Mohamed", "Engineering");
        sara.addSubject(new Subject("Math", 3, 85));
        sara.addSubject(new Subject("Physics", 4, 78));
        sara.addSubject(new Subject("English", 2, 92));
        sara.displayStudentInfo();
        System.out.println("GPA = " + sara.calculateGPA());
    }
}
