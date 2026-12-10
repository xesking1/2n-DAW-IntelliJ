package cat.paucasesnovescifp.unitat3.controller.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CourseDTO {
    private Long id;

    @NotBlank(message = "El nom és obligatori.")
    @Size(max = 100, message = "El nom pot tenir com a màxim 100 caràcters.")
    private String name;

    public CourseDTO() {
    }

    public CourseDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
