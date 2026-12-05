package cat.paucasesnovescifp.unitat3.controller.api.mapper;

import cat.paucasesnovescifp.unitat3.controller.api.dto.CourseDTO;
import cat.paucasesnovescifp.unitat3.domain.entity.Course;

public class CourseMapper {

    public static CourseDTO toDto(Course c){
        return new CourseDTO(c.getId(), c.getName());
    }
}
