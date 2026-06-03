package Service;

import Entity.Faculty;

import java.util.List;

public interface FacultyService {

    Faculty addFaculty(Faculty faculty);

    Faculty searchById(Long id);

    Faculty searchByName(String name);

    Faculty searchByEmail(String email);

    List<Faculty> facultyDetails();
}