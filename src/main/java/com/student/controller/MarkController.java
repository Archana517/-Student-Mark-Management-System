package com.student.controller;

import com.student.dto.StudentMarkDTO;
import com.student.service.MarkService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/marks")
@Validated
@CrossOrigin
public class MarkController {

    private final MarkService s;

    public MarkController(MarkService s) {

        this.s = s;

    }

    @PostMapping
    public ResponseEntity<StudentMarkDTO> add(@Valid @RequestBody StudentMarkDTO d) {

        return ResponseEntity.status(HttpStatus.CREATED).body(s.add(d));

    }

    @GetMapping
    public List<StudentMarkDTO> all() {
        return s.all();

    }

    @GetMapping("/{studentId}")
    public StudentMarkDTO byId(@PathVariable Integer studentId) {

        return s.byId(studentId);

    }

    @PutMapping("/{studentId}")
    public StudentMarkDTO update(@PathVariable Integer studentId, @Valid @RequestBody StudentMarkDTO d) {

        return s.update(studentId, d);

    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> delete(@PathVariable Integer studentId) {

        s.delete(studentId);
        return ResponseEntity.noContent().build();

    }

    @DeleteMapping
    public ResponseEntity<Void> deleteMany(@RequestBody Map<String, List<Integer>> body) {

        s.deleteMany(body.get("ids"));
        return ResponseEntity.noContent().build();

    }

    @GetMapping("/reports/threshold")
    public List<StudentMarkDTO> threshold(@RequestParam @Min(0) @Max(100) Integer minMarks) {

        return s.threshold(minMarks);

    }

    @GetMapping("/reports/subject")
    public List<StudentMarkDTO> subject(@RequestParam @NotBlank String subject) {

        return s.subject(subject);

    }

    @GetMapping("/reports/top")
    public List<StudentMarkDTO> top(@RequestParam(defaultValue = "5") @Min(1) @Max(100) Integer limit) {

        return s.top(limit);

    }

}