package cat.paucasesnovescifp.unitat3.controller.api;

import cat.paucasesnovescifp.unitat3.controller.api.dto.CourseDTO;
import cat.paucasesnovescifp.unitat3.controller.api.mapper.CourseMapper;
import cat.paucasesnovescifp.unitat3.domain.entity.Course;
import cat.paucasesnovescifp.unitat3.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {
    private final CourseService service;

    @Autowired
    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CourseDTO>> getAll(){
        var dtos = service.findAll().stream()
                .map(CourseMapper::toDto).toList();
        return ResponseEntity.ok(dtos);
        //return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getOne(@PathVariable Long id){
        var c = service.findByIdOrThrow(id);
        return ResponseEntity.ok(CourseMapper.toDto(c));
    }

    @PostMapping
    public ResponseEntity<CourseDTO> create(
            @RequestBody @Valid CourseDTO in,
            UriComponentsBuilder uriBuilder){
        Course created = service.create(in.getName());
        URI location = uriBuilder
                .path("/api/v1/courses/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location)
                .body(CourseMapper.toDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDTO> update(
            @PathVariable Long id,
            @RequestBody @Valid CourseDTO in){
        Course updated = service.update(id, in.getName());
        return ResponseEntity.ok(CourseMapper.toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
