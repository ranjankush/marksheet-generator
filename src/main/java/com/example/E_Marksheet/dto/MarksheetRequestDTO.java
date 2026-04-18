package com.example.E_Marksheet.dto;

import java.util.List;

public class MarksheetRequestDTO {

        public String rollNumber;
        public String studentName;
        public Integer semester;

        public List<SubjectMarks> subjects;

        public static class SubjectMarks {
            public Long subjectId;
            public int internalMarks;
            public int externalMarks;
        }
    }

