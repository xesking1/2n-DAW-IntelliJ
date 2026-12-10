package cat.paucasesnovescifp.unitat3.service;

import cat.paucasesnovescifp.unitat3.domain.entity.Course;
import cat.paucasesnovescifp.unitat3.domain.entity.Student;
import cat.paucasesnovescifp.unitat3.repository.StudentRepository;
import cat.paucasesnovescifp.unitat3.service.exceptions.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentService {
    private final StudentRepository repo;
    private final CourseService courseService;

    public StudentService(StudentRepository repo, CourseService courseService) {
        this.repo = repo;
        this.courseService = courseService;
    }

    public Page<Student> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Page<Student> searchByName(String name, Pageable pageable) {
        if (name == null || name.isBlank()) {
            return repo.findAll(pageable);
        }
        return repo.findByNameContainingIgnoreCase(name, pageable);
    }

    public Student findByIdOrThrow(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Student " + id + " not found"));
    }

    public Student create(String name, Integer age, Long courseId) {
        Student s = new Student(name, age);
        if (courseId != null) {
            Course c = courseService.findByIdOrThrow(courseId);
            s.setCourse(c);
        }
        return repo.save(s);
    }

    public Student update(Long id, String name, Integer age, Long courseId) {
        Student s = findByIdOrThrow(id);
        s.setName(name);
        s.setAge(age);
        if (courseId != null) {
            Course c = courseService.findByIdOrThrow(courseId);
            s.setCourse(c);
        } else {
            s.setCourse(null);
        }
        return s; // JPA dirty checking
    }

    public void delete(Long id) {
        Student s = findByIdOrThrow(id);
        repo.delete(s);
    }
}