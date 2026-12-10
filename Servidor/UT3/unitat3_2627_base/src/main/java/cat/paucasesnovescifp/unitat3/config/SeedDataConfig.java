package cat.paucasesnovescifp.unitat3.config;

import cat.paucasesnovescifp.unitat3.domain.entity.Course;
import cat.paucasesnovescifp.unitat3.service.CourseService;
import cat.paucasesnovescifp.unitat3.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedDataConfig {

    @Bean
    CommandLineRunner seedData(CourseService courseService, StudentService studentService) {
        return args -> {
            Course c1 = courseService.create("Mathematics");
            Course c2 = courseService.create("Physics");
            Course c3 = courseService.create("History");

            studentService.create("Alice", 20, c1.getId());
            studentService.create("Bob", 22, c2.getId());
            studentService.create("Carol", 19, null);
            studentService.create("Daniel", 23, c1.getId());
            studentService.create("Eva", 21, c3.getId());
        };
    }
}
