package cat.paucasesnovescifp.unitat2_2627.controller;

import cat.paucasesnovescifp.unitat2_2627.domain.entity.Course;
import cat.paucasesnovescifp.unitat2_2627.domain.entity.Student;
import cat.paucasesnovescifp.unitat2_2627.domain.entity.Teacher;
import cat.paucasesnovescifp.unitat2_2627.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/university")
public class UniversityController {

    private final UniversityService universityService;

    @Autowired
    public UniversityController(UniversityService universityService) {
        this.universityService = universityService;
    }

    //Afegir professors. Metode HTTP? POST
    @PostMapping("/teachers")
    public Long addTeacher(@RequestBody Teacher teacher){
        return universityService.createTeacher(teacher);
    }

    //Afegir students i courses

    @PostMapping("/students")
    public Long addStudent(@RequestBody Student student){
        return universityService.createStudent(student);
    }

    @PostMapping("/courses")
    public Long addCourse(@RequestBody Course course){
        return universityService.createCourse(course);
    }
    //Assignar un professor a un curs
    @PutMapping("/courses/{courseId}/teacher/{teacherId}")
    public void assignTeacher(@PathVariable Long courseId, @PathVariable Long teacherId){
        universityService.assignTeacher(courseId, teacherId);
    }
    //Matricular un alumne a un curs
    @PostMapping("/courses/{courseId}/students/{studentId}")
    public void enrollStudent(@PathVariable Long courseId, @PathVariable Long studentId){
        universityService.enrollStudent(courseId, studentId);
    }

    //obtenir cursos per nom de professor (fullName)
    @GetMapping("/courses/teacher/{name}")
    public List<String> getCoursesByTeacher(@PathVariable String name){
        return universityService.getCourseByTeacher(name);
    }
    //obtenir alumnes a un curs (courseId)
    @GetMapping("/courses/{id}/students")
    public List<String> getStudentsInCourse(@PathVariable Long id){
        return universityService.getStudentsInCourse(id);
    }

    //obtenir alumnes per nom (keyword)
    @GetMapping("/students/search")
    public List<String> searchStudents(@RequestParam String keyword){
        return universityService.searchStudents(keyword);
    }

}
