package cat.paucasesnovescifp.unitat3.service;

import cat.paucasesnovescifp.unitat3.domain.entity.Course;
import cat.paucasesnovescifp.unitat3.repository.CourseRepository;
import cat.paucasesnovescifp.unitat3.service.exceptions.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseService {
    private final CourseRepository repo;

    public CourseService(CourseRepository repo) { this.repo = repo; }

    public List<Course> findAll() { return repo.findAll(); }

    public Course findByIdOrThrow(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Course " + id + " not found"));
    }

    public Course create(String name) {
        return repo.save(new Course(name));
    }

    public Course update(Long id, String name) {
        Course c = findByIdOrThrow(id);
        c.setName(name);
        return c;
    }

    public void delete(Long id) {
        Course c = findByIdOrThrow(id);
        repo.delete(c);
    }
}
