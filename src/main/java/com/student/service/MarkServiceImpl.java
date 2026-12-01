package com.student.service;

import com.student.dto.StudentMarkDTO;
import com.student.entity.StudentMark;
import com.student.repository.MarkRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@Service
@Transactional
public class MarkServiceImpl implements MarkService {

    private final MarkRepository r;

    public MarkServiceImpl(MarkRepository r) {
        this.r = r;
    }

    private StudentMarkDTO dto(StudentMark x) {
        return new StudentMarkDTO(
                x.getStudentId(),
                x.getStudentName(),
                x.getSubject(),
                x.getMarks(),
                x.getExamDate()
        );
    }

    private StudentMark entity(StudentMarkDTO d) {

        StudentMark x = new StudentMark();

        x.setStudentName(d.getStudentName().trim());
        x.setSubject(d.getSubject().trim());
        x.setMarks(d.getMarks());
        x.setExamDate(d.getExamDate());

        return x;
    }

    public StudentMarkDTO add(StudentMarkDTO d) {
        return dto(r.save(entity(d)));
    }

    @Transactional(readOnly = true)
    public List<StudentMarkDTO> all() {
        return r.findAll().stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public StudentMarkDTO byId(Integer id) {
        return dto(r.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Record not found: " + id)));
    }

    public StudentMarkDTO update(Integer id, StudentMarkDTO d) {

        StudentMark x = r.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Record not found: " + id));

        x.setStudentName(d.getStudentName().trim());
        x.setSubject(d.getSubject().trim());
        x.setMarks(d.getMarks());
        x.setExamDate(d.getExamDate());

        return dto(r.save(x));
    }

    public void delete(Integer id) {

        if (!r.existsById(id))
            throw new IllegalArgumentException("Record not found: " + id);

        r.deleteById(id);
    }

    public void deleteMany(List<Integer> ids) {

        if (ids == null || ids.isEmpty())
            throw new IllegalArgumentException("Select records first");

        r.deleteAllById(ids);
    }

    @Transactional(readOnly = true)
    public List<StudentMarkDTO> threshold(Integer n) {
        return r.findByMarksGreaterThanEqual(n).stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public List<StudentMarkDTO> subject(String s) {
        return r.findBySubjectIgnoreCase(s.trim()).stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public List<StudentMarkDTO> top(Integer n) {
        return r.findTopNByOrderByMarksDesc(PageRequest.of(0, n))
                .stream().map(this::dto).toList();
    }

}