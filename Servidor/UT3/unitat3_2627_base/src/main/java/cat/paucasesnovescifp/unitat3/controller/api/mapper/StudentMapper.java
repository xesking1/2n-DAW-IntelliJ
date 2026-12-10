package cat.paucasesnovescifp.unitat3.controller.api.mapper;

import cat.paucasesnovescifp.unitat3.controller.api.dto.StudentDTO;
import cat.paucasesnovescifp.unitat3.domain.entity.Course;
import cat.paucasesnovescifp.unitat3.domain.entity.Student;

public class StudentMapper {
    public static StudentDTO toDto(Student s){
        Course c = s.getCourse();
        Long courseId = (c != null) ? c.getId() : null;
        String courseName = (c != null) ? c.getName() : null;
        return new StudentDTO(
                s.getId(),
                s.getName(),
                s.getAge(),
                courseId,
                courseName
        );

    }
}
