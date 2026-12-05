package cat.paucasesnovescifp.unitat2_2627.repository;

import cat.paucasesnovescifp.unitat2_2627.domain.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    //Estudiants que contenen una paraula al nom
    List<Student> findByFullNameContainingIgnoreCase(String keyword);
}
