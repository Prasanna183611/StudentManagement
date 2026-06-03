package Service.Implementation;

import Entity.Faculty;
import Exception.FacultyAlreadyExists;
import Exception.FacultyNotFound;
import Exception.ValidationException;
import Repository.FacultyRepository;
import Repository.ImplRepo.ImplFacultyRepository;
import Service.FacultyService;
import Util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class ImplFacultyService
        implements FacultyService {

    private final FacultyRepository
            facultyRepository;

    public ImplFacultyService() {
        this.facultyRepository = new ImplFacultyRepository();
    }

    @Override
    public Faculty addFaculty(
            Faculty faculty) {

        validateFaculty(faculty);

        facultyRepository.findByEmail(
                faculty.getFacultyEmail()
        ).ifPresent(existing -> {

            throw new FacultyAlreadyExists(
                    faculty.getFacultyEmail()
            );
        });

        faculty.setFacultyId(
                IdGenerator.generateFacultyId()
        );

        if (faculty.getCourseIds() == null) {

            faculty.setCourseIds(
                    new ArrayList<>()
            );
        }

        return facultyRepository.save(
                faculty
        );
    }

    @Override
    public Faculty searchById(
            Long id) {

        return facultyRepository.findById(id)
                .orElseThrow(() ->
                        new FacultyNotFound(
                                "Faculty does not exist with given id " + id
                        ));
    }

    @Override
    public Faculty searchByName(
            String name) {

        return facultyRepository.findByName(name)
                .orElseThrow(() ->
                        new FacultyNotFound(
                                "Faculty not found with name : "
                                        + name
                        ));
    }

    @Override
    public Faculty searchByEmail(
            String email) {

        return facultyRepository.findByEmail(email)
                .orElseThrow(() ->
                        new FacultyNotFound(
                                "Faculty not found with email : "
                                        + email
                        ));
    }

    @Override
    public List<Faculty> facultyDetails() {

        List<Faculty> faculties =
                facultyRepository.findAll();

        if (faculties.isEmpty()) {

            throw new FacultyNotFound(
                    "No faculties available"
            );
        }

        return faculties;
    }

    private void validateFaculty(
            Faculty faculty) {

        if (faculty == null) {

            throw new ValidationException(
                    "Faculty cannot be null"
            );
        }

        if (faculty.getFacultyName() == null
                || faculty.getFacultyName().isBlank()) {

            throw new ValidationException(
                    "Faculty name cannot be empty"
            );
        }

        if (faculty.getFacultyEmail() == null
                || faculty.getFacultyEmail().isBlank()) {

            throw new ValidationException(
                    "Faculty email cannot be empty"
            );
        }

        if (faculty.getFacultyDepartment()
                == null) {

            throw new ValidationException(
                    "Department cannot be empty"
            );
        }
    }
}