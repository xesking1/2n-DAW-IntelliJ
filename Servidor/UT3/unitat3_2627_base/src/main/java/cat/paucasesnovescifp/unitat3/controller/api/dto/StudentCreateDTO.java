package cat.paucasesnovescifp.unitat3.controller.api.dto;

import jakarta.validation.constraints.*;

public class StudentCreateDTO {

    @NotBlank(message = "El nom és obligatori.")
    @Size(max = 60, message = "El nom pot tenir com a màxim 60 caràcters.")
    private String name;

    @NotNull(message = "L'edat és obligatòria.")
    @Min(value = 0, message = "L'edat no pot ser negativa.")
    @Max(value = 140, message = "L'edat no pot superar 140.")
    private Integer age;

    //Curs opcional, null deixa a l'estudiant sense curs assignat
    private Long courseId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}
