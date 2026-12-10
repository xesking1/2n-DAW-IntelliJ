package cat.paucasesnovescifp.unitat2_2627.domain.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "COURSE")
public class Course {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    private int credits;

    /*
        Relació ManyToOne
            - molts cursos poden tenir el mateix professor
            - La clau forana queda a COURSE (columna teacher_id)
     */

    @ManyToOne //Crea relació
    @JoinColumn(name = "teacher_id") //Canvia nom de columna de BBDD de COURSE.TEACHER a COURSE.TEACHER_ID
    private Teacher teacher; //No long, sinó directament tot el teacher

    /*
        Relació @ManyToMany
        - Un curs pot tenir molts estudiants
        - Un estudiant pot estar a molts de cursos
        - Necessitam una taula intermèdia (ENROLLMENT) amb dues claus foranees
     */

    @ManyToMany
    @JoinTable(
            name="ENROLLMENT",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public Long getId() {
        return id;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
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

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}
