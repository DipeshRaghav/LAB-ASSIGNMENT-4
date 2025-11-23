import java.util.*;
import java.io.*;
public class StudentManager {
    private List<Student> list = new ArrayList<>();
    public void load(String path) throws IOException {
        List<String> lines = FileUtil.readLines(path);
        for (String l: lines) {
            // expected csv: roll,name,email,course,marks
            String[] parts = l.split(",", -1);
            if (parts.length >=5) {
                int roll = Integer.parseInt(parts[0]);
                String name = parts[1];
                String email = parts[2];
                String course = parts[3];
                double marks = Double.parseDouble(parts[4]);
                list.add(new Student(roll,name,email,course,marks));
            }
        }
    }
    public void save(String path) throws IOException {
        List<String> out = new ArrayList<>();
        for (Student s: list) out.add(s.getRollNo() + "," + s.getName() + "," + s.email + "," + s.course + "," + s.marks);
        FileUtil.writeLines(path, out);
    }
    public void add(Student s){ list.add(s); }
    public List<Student> getAll(){ return list; }
    public void sortByMarksDesc(){ list.sort(Comparator.comparingDouble(st -> -st.marks)); }
}
