import java.util.*;

class Student {
    int id;
    String name;
    List<Course> enrolledCourses = new ArrayList<>();

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Instructor {
    int id;
    String name;
    List<Course> createdCourses = new ArrayList<>();

    Instructor(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Course {
    int id;
    String title;
    Instructor instructor;
    List<Student> enrolledStudents = new ArrayList<>();

    Course(int id, String title, Instructor instructor) {
        this.id = id;
        this.title = title;
        this.instructor = instructor;
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();
    static List<Instructor> instructors = new ArrayList<>();
    static List<Course> courses = new ArrayList<>();
    static int studentId = 1, instructorId = 1, courseId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Simple LMS CLI =====");
            System.out.println("1. Register Student");
            System.out.println("2. Register Instructor");
            System.out.println("3. Create Course (Instructor)");
            System.out.println("4. Enroll Student in Course");
            System.out.println("5. View All Courses");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> registerStudent();
                case 2 -> registerInstructor();
                case 3 -> createCourse();
                case 4 -> enrollStudent();
                case 5 -> viewCourses();
                case 6 -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void registerStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        Student s = new Student(studentId++, name);
        students.add(s);
        System.out.println("Student registered with ID: " + s.id);
    }

    static void registerInstructor() {
        System.out.print("Enter instructor name: ");
        String name = sc.nextLine();
        Instructor i = new Instructor(instructorId++, name);
        instructors.add(i);
        System.out.println("Instructor registered with ID: " + i.id);
    }

    static void createCourse() {
        if (instructors.isEmpty()) {
            System.out.println("No instructors found. Register an instructor first!");
            return;
        }
        System.out.print("Enter instructor ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        Instructor inst = findInstructorById(id);
        if (inst == null) {
            System.out.println("Invalid instructor ID.");
            return;
        }
        System.out.print("Enter course title: ");
        String title = sc.nextLine();
        Course c = new Course(courseId++, title, inst);
        courses.add(c);
        inst.createdCourses.add(c);
        System.out.println("Course created with ID: " + c.id);
    }

    static void enrollStudent() {
        if (students.isEmpty() || courses.isEmpty()) {
            System.out.println("Register students and courses first!");
            return;
        }
        System.out.print("Enter student ID: ");
        int sid = sc.nextInt();
        System.out.print("Enter course ID: ");
        int cid = sc.nextInt();
        sc.nextLine();

        Student s = findStudentById(sid);
        Course c = findCourseById(cid);
        if (s == null || c == null) {
            System.out.println("Invalid student or course ID.");
            return;
        }
        if (s.enrolledCourses.contains(c)) {
            System.out.println("Student already enrolled in this course!");
            return;
        }

        s.enrolledCourses.add(c);
        c.enrolledStudents.add(s);
        System.out.println("Student enrolled successfully!");
    }

    static void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("\nAvailable Courses:");
        for (Course c : courses) {
            System.out.println("ID: " + c.id + ", Title: " + c.title + ", Instructor: " + c.instructor.name +
                    ", Enrolled Students: " + c.enrolledStudents.size());
        }
    }

    static Student findStudentById(int id) {
        for (Student s : students) if (s.id == id) return s;
        return null;
    }

    static Instructor findInstructorById(int id) {
        for (Instructor i : instructors) if (i.id == id) return i;
        return null;
    }

    static Course findCourseById(int id) {
        for (Course c : courses) if (c.id == id) return c;
        return null;
    }
}
