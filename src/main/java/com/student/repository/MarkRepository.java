package com.student.repository;

import com.student.entity.StudentMark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MarkRepository extends JpaRepository<StudentMark, Integer> {

    List<StudentMark> findByMarksGreaterThanEqual(Integer minMarks);

    List<StudentMark> findBySubjectIgnoreCase(String subject);

    List<StudentMark> findTopNByOrderByMarksDesc(Pageable pageable);

}