package cat.paucasesnovescifp.unitat2_2627.service;

import cat.paucasesnovescifp.unitat2_2627.domain.entity.Course;
import cat.paucasesnovescifp.unitat2_2627.domain.entity.Student;
import cat.paucasesnovescifp.unitat2_2627.domain.entity.Teacher;
import cat.paucasesnovescifp.unitat2_2627.repository.CourseRepository;
import cat.paucasesnovescifp.unitat2_2627.repository.StudentRepository;
import cat.paucasesnovescifp.unitat2_2627.repository.TeacherRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional //Manté oberta la transacció mentre accedim a col·leccions
public class UniversityService {
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    @Autowired
    public UniversityService(CourseRepository courseRepository,
            TeacherRepository teacherRepository,
            StudentRepository studentRepository){
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    public Long createTeacher(Teacher teacher){
        return teacherRepository.save(teacher).getId();
    }

    public Long createStudent(Student student){
        return studentRepository.save(student).getId();
    }

    public Long createCourse(Course course){
        return courseRepository.save(course).getId();
    }

    public void assignTeacher(Long courseId, Long teacherId){
        Course course = courseRepository.findById(courseId).orElseThrow();
        Teacher teacher = teacherRepository.findById(teacherId).orElseThrow();
        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void enrollStudent(Long courseId, Long studentId){
        Course course = courseRepository.findById(courseId).orElseThrow();
        Student student = studentRepository.findById(studentId).orElseThrow();
        if (!course.getStudents().contains(student)){
            course.getStudents().add(student);
        }
        courseRepository.save(course);
    }

    public List<String> getCourseByTeacher(String name){
        return courseRepository.findByTeacherFullName(name)
                .stream()
                .map(Course::getName)
                .toList();
    }

    public List<String> getStudentsInCourse(Long id){
        Course course = courseRepository.findById(id).orElseThrow();
        return course.getStudents()
                .stream()
                .map(Student::getFullName)
                .toList();
    }

    public List<String> searchStudents(String keyword){
        return studentRepository.findByFullNameContainingIgnoreCase(keyword)
                .stream()
                .map(Student::getFullName)
                .toList();
    }

}
