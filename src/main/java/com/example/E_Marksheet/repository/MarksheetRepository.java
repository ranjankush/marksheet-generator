package com.example.E_Marksheet.repository;

import com.example.E_Marksheet.dto.MarksheetListDTO;
import com.example.E_Marksheet.model.Marksheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarksheetRepository extends JpaRepository<Marksheet, Long> {
    List<Marksheet> findByRollNumber(String rollNumber);
    @Query("""
SELECT m FROM Marksheet m
WHERE LOWER(m.rollNumber) = LOWER(:rollNumber)
AND LOWER(m.studentName) = LOWER(:studentName)
AND m.semester = :semester
""")
    List<Marksheet> findCaseInsensitiveBySemester(
            @Param("rollNumber") String rollNumber,
            @Param("studentName") String studentName,
            @Param("semester") Integer semester
    );



    @Query("""
        SELECT new com.example.E_Marksheet.dto.MarksheetListDTO(
            m.id,
            m.rollNumber,
            m.studentName,
            m.semester
        )
        FROM Marksheet m
    """)
        List<MarksheetListDTO> findAllMarksheetList();

    Optional<Marksheet> findByRollNumberAndSemester(
            String rollNumber,
            Integer semester
    );

    boolean existsByRollNumberAndSemester(String rollNumber, Integer semester);


}

