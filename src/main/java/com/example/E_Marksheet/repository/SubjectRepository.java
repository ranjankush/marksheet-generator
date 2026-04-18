package com.example.E_Marksheet.repository;

import com.example.E_Marksheet.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findBySemester(Integer semester);


    Optional<Subject> findBySubjectCode(String subjectCode);
    List<Subject> findByCourseIdAndSemester(Long courseId, Integer semester);

    @Query("""
    SELECT s
    FROM Subject s
    WHERE s.course.id = :courseId
      AND s.semester = :semester
""")
    List<Subject> findByCourseIdAndSemester(
            @Param("courseId") Long courseId,
            @Param("semester") int semester
    );

}
