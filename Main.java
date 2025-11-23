import java.util.*; import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentManager mgr = new StudentManager();
        String dataFile = "students.txt";
        mgr.load(dataFile); // if exists
        System.out.println("Loaded students: " + mgr.getAll().size());
        mgr.add(new Student(101, "Ankit", "ankit@mail.com", "B.Tech", 85.5));
        mgr.add(new Student(102, "Riya", "riya@mail.com", "M.Tech", 91.0));
        mgr.sortByMarksDesc();
        for (Student s: mgr.getAll()) s.displayInfo();
        mgr.save(dataFile);
        sc.close();
    }
}
