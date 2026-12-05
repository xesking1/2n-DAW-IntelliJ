package cat.paucasesnovescifp.unitat2_2627.repository;

import cat.paucasesnovescifp.unitat2_2627.domain.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    //Cursos amb més de X credits
    List<Course> findByCreditsGreaterThan(int credits);

    //Cursos impartits per un professor (via relació)
    List<Course> findByTeacherFullName(String fullName);
}
