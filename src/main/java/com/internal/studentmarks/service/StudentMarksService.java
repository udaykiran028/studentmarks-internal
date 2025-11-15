package com.internal.studentmarks.service;

import com.internal.studentmarks.model.StudentMarks;
import com.internal.studentmarks.repository.StudentMarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentMarksService {

    @Autowired
    private StudentMarksRepository repo;

    public List<StudentMarks> getAll() {
        return repo.findAll();
    }

    public StudentMarks getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public StudentMarks add(StudentMarks student) {
        return repo.save(student);
    }

    public StudentMarks update(int id, StudentMarks updated) {
        StudentMarks existing = getById(id);
        existing.setName(updated.getName());
        existing.setMaths(updated.getMaths());
        existing.setPhysics(updated.getPhysics());
        existing.setChemistry(updated.getChemistry());
        return repo.save(existing);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}
