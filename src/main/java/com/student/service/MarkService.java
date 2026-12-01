package com.student.service;

import com.student.dto.StudentMarkDTO;
import java.util.List;

public interface MarkService {

    StudentMarkDTO add(StudentMarkDTO d);

    List<StudentMarkDTO> all();

    StudentMarkDTO byId(Integer id);

    StudentMarkDTO update(Integer id, StudentMarkDTO d);

    void delete(Integer id);

    void deleteMany(List<Integer> ids);

    List<StudentMarkDTO> threshold(Integer n);

    List<StudentMarkDTO> subject(String s);

    List<StudentMarkDTO> top(Integer n);

}