package com.internal.studentmarks.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentMarks {
    private int id;
    private String name;
    private int maths;
    private int physics;
    private int chemistry;
}