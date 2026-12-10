package cat.paucasesnovescifp.unitat3.controller.api.dto;

public class StudentDTO {
    private Long id;
    private String name;
    private int age;
    private Long courseId;
    private String courseName;

    public StudentDTO() {
    }

    public StudentDTO(Long id, String name, int age, Long courseId, String courseName) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }


}
