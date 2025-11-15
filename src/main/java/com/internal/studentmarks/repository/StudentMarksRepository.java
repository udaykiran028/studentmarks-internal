package com.internal.studentmarks.repository;

import com.internal.studentmarks.model.StudentMarks;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StudentMarksRepository {

    private Map<Integer, StudentMarks> studentMap = new HashMap<>();

    public List<StudentMarks> findAll() {
        return new ArrayList<>(studentMap.values());
    }

    public Optional<StudentMarks> findById(int id) {
        return Optional.ofNullable(studentMap.get(id));
    }

    public StudentMarks save(StudentMarks student) {
        studentMap.put(student.getId(), student);
        return student;
    }

    public void deleteById(int id) {
        studentMap.remove(id);
    }

    public boolean existsById(int id) {
        return studentMap.containsKey(id);
    }
}
