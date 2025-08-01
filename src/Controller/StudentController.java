package Controller;

import Model.Student;
import java.util.*;

public class StudentController {
    private Map<Integer, Student> studentDB = new HashMap<>();

    public boolean addStudent(Student student) {
        if (studentDB.containsKey(student.getId())) return false;
        studentDB.put(student.getId(), student);
        return true;
    }

    public boolean updateStudent(int id, String name, int age, String course) {
        Student s = studentDB.get(id);
        if (s == null) return false;
        s.setName(name);
        s.setAge(age);
        s.setCourse(course);
        return true;
    }

    public boolean deleteStudent(int id) {
        return studentDB.remove(id) != null;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentDB.values());
    }

    public boolean studentExists(int id) {
        return studentDB.containsKey(id);
    }
}
