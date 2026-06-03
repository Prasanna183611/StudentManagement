package Service;

import Entity.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(Student student);
    Student searchById(Long id);
    Student searchByName(String name);
    Student searchByEmail(String email);
    List<Student> studentDetails();

}
