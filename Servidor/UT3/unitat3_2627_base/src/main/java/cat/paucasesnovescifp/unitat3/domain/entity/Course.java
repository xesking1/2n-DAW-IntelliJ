package cat.paucasesnovescifp.unitat3.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Student> students = new ArrayList<>();

    public Course() {}
    public Course(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public List<Student> getStudents() { return students; }
    public void setName(String name) { this.name = name; }
}
