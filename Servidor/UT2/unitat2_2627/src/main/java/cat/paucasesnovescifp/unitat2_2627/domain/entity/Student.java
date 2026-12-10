package cat.paucasesnovescifp.unitat2_2627.domain.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "STUDENT")
public class Student {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column
    private String email;

    /*
        No tornam a crear taula de relació, sols a una de les dues bandes
        Però hem d'informar per on mapejam la relació
        Això serà per el nom de l'atribut de l'altra entitat.
        En aquest cas, Course te un atribut tipus List que es diu
        students, i aquí n'informam el nom.
     */
    @ManyToMany(mappedBy = "students")
    private List<Course> courses = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
