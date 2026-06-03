package Repository.ImplRepo;

import Entity.Faculty;
import Repository.FacultyRepository;

import java.util.*;

public class ImplFacultyRepository
        implements FacultyRepository {

    private static final Map<Long, Faculty> faculties =
            new HashMap<>();

    @Override
    public Faculty save(Faculty faculty) {

        if (faculty == null) {
            throw new IllegalArgumentException(
                    "Faculty cannot be null"
            );
        }

        if (faculty.getFacultyId() == null) {
            throw new IllegalArgumentException(
                    "Faculty Id cannot be null"
            );
        }

        faculties.put(
                faculty.getFacultyId(),
                faculty
        );

        return faculty;
    }

    @Override
    public Optional<Faculty> findById(Long facultyId) {

        if (facultyId == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(
                faculties.get(facultyId)
        );
    }

    @Override
    public Optional<Faculty> findByEmail(String email) {

        if (email == null ||
                email.isBlank()) {

            return Optional.empty();
        }

        return faculties.values()
                .stream()
                .filter(faculty ->
                        faculty.getFacultyEmail()
                                .equalsIgnoreCase(email))
                .findFirst();
    }

    @Override
    public Optional<Faculty> findByName(String name) {

        if (name == null ||
                name.isBlank()) {

            return Optional.empty();
        }
// return faculties.values()
//                .stream()
//                .filter(faculty ->
//                        faculty.getFacultyEmail()
//                                .equalsIgnoreCase(email))
        return faculties.values()
                .stream()
                .filter(faculty ->
                        faculty.getFacultyName()
                                .equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public List<Faculty> findAll() {

        return new ArrayList<>(
                faculties.values()
        );
    }

    @Override
    public boolean deleteById(Long facultyId) {

        return faculties.remove(facultyId)
                != null;
    }

    @Override
    public boolean existsById(Long facultyId) {

        return faculties.containsKey(
                facultyId
        );
    }
}