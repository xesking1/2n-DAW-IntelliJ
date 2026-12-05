package cat.paucasesnovescifp.unitat3.controller.api;

import cat.paucasesnovescifp.unitat3.controller.api.dto.StudentCreateDTO;
import cat.paucasesnovescifp.unitat3.controller.api.dto.StudentDTO;
import cat.paucasesnovescifp.unitat3.controller.api.mapper.StudentMapper;
import cat.paucasesnovescifp.unitat3.domain.entity.Student;
import cat.paucasesnovescifp.unitat3.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService service;

    @Autowired
    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<StudentDTO>> getAll(@PageableDefault(size = 5, sort = "name") Pageable pageable){
        Page<StudentDTO> page = service.findAll(pageable)
                .map(StudentMapper::toDto);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<StudentDTO>> searchByName(
            @RequestParam(required = false) String name,
            @PageableDefault(size = 5) Pageable pageable){
        var page = service.searchByName(name, pageable).map(StudentMapper::toDto);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getOne(@PathVariable Long id){
        var s = service.findByIdOrThrow(id);
        return ResponseEntity.ok(StudentMapper.toDto(s));
    }

    @PostMapping
    public ResponseEntity<StudentDTO> create(@Valid @RequestBody  StudentCreateDTO in,
                                             UriComponentsBuilder uriBuilder){

        Student created = service.create(in.getName(), in.getAge(), in.getCourseId());
        URI location = uriBuilder
                .path("/api/v1/students/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location)
                .body(StudentMapper.toDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> update(
            @PathVariable Long id,
            @RequestBody @Valid StudentCreateDTO in){
        Student updated = service.update(id, in.getName(), in.getAge(), in.getCourseId());
        return ResponseEntity.ok(StudentMapper.toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
