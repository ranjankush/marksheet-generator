package com.example.E_Marksheet.service;

import com.example.E_Marksheet.dto.*;
import com.example.E_Marksheet.model.*;
import com.example.E_Marksheet.repository.*;
import jakarta.transaction.Transactional;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdminService {

    @Autowired private StudentRepository studentRepo;
    @Autowired private FacultyRepository facultyRepo;
    @Autowired private SubjectRepository subjectRepo;
    @Autowired private CourseRepository courseRepo;
    @Autowired private MarksheetRepository marksheetRepo;
    @Autowired private RoleRepository roleRepo;
    @Autowired private PasswordEncoder encoder;

    @Autowired
    private MarksheetItemRepository marksheetItemRepo;

    // Create student
    public Students createUser(CreateUserRequest req) {
        // basic validation
        if (req.getRollNumber() == null || req.getRollNumber().isBlank()) {
            throw new IllegalArgumentException("rollNumber is required");
        }
        if (req.getName() == null || req.getName().isBlank()) {
            throw new IllegalArgumentException("name is required");
        }

        // check duplicates
        if (studentRepo.findByRollNumber(req.getRollNumber()).isPresent()) {
            throw new RuntimeException("Student with rollNumber already exists: " + req.getRollNumber());
        }
        if (req.getEmail() != null && !req.getEmail().isBlank()
                && studentRepo.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Student with email already exists: " + req.getEmail());
        }

        Role r = roleRepo.findByName("STUDENT")
                .orElseThrow(() -> new RuntimeException("STUDENT role missing, create it before adding students"));

        Students s = new Students();
        s.setRollNumber(req.getRollNumber());
        s.setName(req.getName());
        s.setEmail(req.getEmail());
        // default password = rollNumber (encoded)
        s.setPassword(encoder.encode(req.getRollNumber()));
        s.setEnabled(true);
        s.setRole(r);

        return studentRepo.save(s);
    }

    public List<Students> getAllUsers() { return studentRepo.findAll(); }

    public Students getUserById(Long id) { return studentRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found: " + id)); }

    public void deleteUser(Long id) {
        if (!studentRepo.existsById(id)) throw new RuntimeException("Student not found: " + id);
        studentRepo.deleteById(id);
    }

    // Faculty
    public Faculty createFaculty(Faculty f) {
        if (f.getEmployeeId() == null || f.getEmployeeId().isBlank()) {
            throw new IllegalArgumentException("employeeId is required");
        }
        if (f.getName() == null || f.getName().isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (facultyRepo.findByEmployeeId(f.getEmployeeId()).isPresent()) {
            throw new RuntimeException("Faculty with employeeId already exists: " + f.getEmployeeId());
        }
        if (f.getEmail() != null && !f.getEmail().isBlank() && facultyRepo.findByEmail(f.getEmail()).isPresent()) {
            throw new RuntimeException("Faculty with email already exists: " + f.getEmail());
        }

        Role facultyRole = roleRepo.findByName("FACULTY")
                .orElseThrow(() -> new RuntimeException("FACULTY role missing, create it before adding faculty"));

        // set default password = employeeId
        f.setPassword(encoder.encode(f.getEmployeeId()));
        f.setRole(facultyRole);
        f.setEnabled(true);
        return facultyRepo.save(f);
    }

    public List<Faculty> listFaculty() { return facultyRepo.findAll(); }

    public Faculty updateFaculty(Long id, Faculty updated) {
        Faculty f = facultyRepo.findById(id).orElseThrow(() -> new RuntimeException("Faculty not found: " + id));
        if (updated.getName() != null && !updated.getName().isBlank()) f.setName(updated.getName());
        if (updated.getEmail() != null && !updated.getEmail().isBlank()) f.setEmail(updated.getEmail());
        // Do not change employeeId or password here unless explicit endpoint
        return facultyRepo.save(f);
    }

    public void resetFacultyPassword(Long id, String newPassword) {
        Faculty f = facultyRepo.findById(id).orElseThrow(() -> new RuntimeException("Faculty not found: " + id));
        if (newPassword == null || newPassword.isBlank()) {
            throw new IllegalArgumentException("newPassword is required");
        }
        f.setPassword(encoder.encode(newPassword));
        facultyRepo.save(f);
    }

    public void deleteFaculty(Long id) {
        if (!facultyRepo.existsById(id)) throw new RuntimeException("Faculty not found: " + id);
        facultyRepo.deleteById(id);
    }

    // Subjects
//    public Subject createSubject(Subject s) {
//
//        if (s.getSubjectCode() == null || s.getSubjectCode().isBlank()) {
//            throw new IllegalArgumentException("subjectCode required");
//        }
//
//        if (s.getCourse() == null || s.getCourse().getId() == null) {
//            throw new IllegalArgumentException("course is required");
//        }
//
//        if (s.getSemester() <= 0) {
//            throw new IllegalArgumentException("semester is required");
//        }
//
//        Optional<Subject> existing =
//                subjectRepo.findByCourseIdAndSemester(
//                                s.getCourse().getId(),
//                                s.getSemester()
//                        ).stream()
//                        .filter(sub -> sub.getSubjectCode().equals(s.getSubjectCode()))
//                        .findFirst();
//
//        if (existing.isPresent()) {
//            throw new RuntimeException("Subject already exists for this course & semester");
//        }
//
//        return subjectRepo.save(s);
//    }
//
//
//    public List<Subject> getSubjects() { return subjectRepo.findAll(); }
//
//    public Subject updateSubject(Long id, Subject updated) {
//        Subject s = subjectRepo.findById(id).orElseThrow(() -> new RuntimeException("Subject not found: " + id));
//        if (updated.getSubjectName() != null) s.setSubjectName(updated.getSubjectName());
//        if (updated.getMaxMarks() > 0) s.setMaxMarks(updated.getMaxMarks());
//        if (updated.getSemester() > 0) s.setSemester(updated.getSemester());
//        return subjectRepo.save(s);
//    }
//
//    public void deleteSubject(Long id) {
//        if (!subjectRepo.existsById(id)) throw new RuntimeException("Subject not found: " + id);
//        subjectRepo.deleteById(id);
//    }

    // ================= CREATE SUBJECT =================
    public Subject createSubject(Subject s) {

        if (s.getSubjectCode() == null || s.getSubjectCode().isBlank()) {
            throw new IllegalArgumentException("subjectCode required");
        }

        if (s.getCourse() == null || s.getCourse().getId() == null) {
            throw new IllegalArgumentException("course is required");
        }

        if (s.getSemester() <= 0) {
            throw new IllegalArgumentException("semester is required");
        }

        Optional<Subject> existing =
                subjectRepo.findByCourseIdAndSemester(
                                s.getCourse().getId(),
                                s.getSemester()
                        ).stream()
                        .filter(sub -> sub.getSubjectCode().equals(s.getSubjectCode()))
                        .findFirst();

        if (existing.isPresent()) {
            throw new RuntimeException("Subject already exists for this course & semester");
        }

        return subjectRepo.save(s);
    }

    // ================= CREATE FROM DTO =================
    public Subject createSubjectFromDTO(SubjectDTO dto) {

        Course course = courseRepo.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Subject s = new Subject();
        s.setSubjectCode(dto.getSubjectCode());
        s.setSubjectName(dto.getSubjectName());
        s.setSemester(dto.getSemester());
        s.setMaxMarks(dto.getMaxMarks());
        s.setCourse(course);

        return createSubject(s); // reuse validation logic
    }

    // ================= GET SUBJECTS COURSE + SEM =================
    public List<Subject> getSubjectsByCourseAndSemester(Long courseId, int semester) {
        return subjectRepo.findByCourseIdAndSemester(courseId, semester);
    }

    // ================= UPDATE =================
    public Subject updateSubject(Long id, Subject updated) {
        Subject s = subjectRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        if (updated.getSubjectName() != null)
            s.setSubjectName(updated.getSubjectName());

        if (updated.getMaxMarks() > 0)
            s.setMaxMarks(updated.getMaxMarks());

        return subjectRepo.save(s);
    }

    // ================= DELETE =================
    public void deleteSubject(Long id) {
        if (!subjectRepo.existsById(id))
            throw new RuntimeException("Subject not found");
        subjectRepo.deleteById(id);
    }

    // Courses
    public Course createCourse(Course c) { return courseRepo.save(c); }
    public List<Course> getCourses() { return courseRepo.findAll(); }
    public Course updateCourse(Long id, Course updated) {
        Course c = courseRepo.findById(id).orElseThrow(() -> new RuntimeException("Course not found: " + id));
        if (updated.getCode() != null) c.setCode(updated.getCode());
        if (updated.getName() != null) c.setName(updated.getName());
        if (updated.getDescription() != null) c.setDescription(updated.getDescription());
        return courseRepo.save(c);
    }
    public void deleteCourse(Long id) {
        if (!courseRepo.existsById(id)) throw new RuntimeException("Course not found: " + id);
        courseRepo.deleteById(id);
    }

    // Marksheets
    public List<MarksheetListDTO> getAllMarksheets() {
        return marksheetRepo.findAllMarksheetList();
    }

    @Transactional
    public MarksheetItem adminUpdateMarksheetItem(
            Long itemId,
            UpdateMarksheetItemDTO dto) {

        MarksheetItem item = marksheetItemRepo.findById(itemId)
                .orElseThrow(() ->
                        new RuntimeException("Marksheet item not found: " + itemId)
                );

        item.setInternalMarks(dto.getInternalMarks());
        item.setExternalMarks(dto.getExternalMarks());

        int total = dto.getInternalMarks() + dto.getExternalMarks();
        item.setTotalMarks(total);
        item.setGrade(calculateGrade(total));

        return marksheetItemRepo.save(item);
    }


    public void deleteMarksheet(Long id) {
        if (!marksheetRepo.existsById(id)) throw new RuntimeException("Marksheet not found: " + id);
        marksheetRepo.deleteById(id);
    }

    // helper
    private String calculateGrade(int total) {
        return total >= 90 ? "A+" :
                total >= 80 ? "A" :
                        total >= 70 ? "B" :
                                total >= 60 ? "C" :
                                        total >= 50 ? "D" : "F";
    }

//    public Marksheet getMarksheetById(Long id) {
//        return marksheetRepo.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("Marksheet not found: " + id)
//                );
//    }

    public AdminMarksheetViewDTO getMarksheetById(Long id) {

        Marksheet m = marksheetRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Marksheet not found"));

        List<SubjectMarksDTO> subjects = m.getItems().stream().map(item -> {
            SubjectMarksDTO dto = new SubjectMarksDTO();
            dto.setSubjectId(item.getSubject().getId());
            dto.setSubjectName(item.getSubject().getSubjectName());
            dto.setInternalMarks(item.getInternalMarks());
            dto.setExternalMarks(item.getExternalMarks());
            dto.setTotalMarks(item.getTotalMarks());
            dto.setGrade(item.getGrade());
            return dto;
        }).toList();

        return new AdminMarksheetViewDTO(
                m.getId(),
                m.getStudentName(),     // ✅ FLAT FIELD
                m.getRollNumber(),      // ✅ FLAT FIELD
                m.getSemester(),        // ✅ FLAT FIELD
                "B.Tech",               // or m.getCourseName() if exists
                subjects
        );
    }




    // ✅ PUT THE METHOD HERE (inside AdminService)
    private String getCellValueAsString(Cell cell) {
        if (cell == null) return null;

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    yield cell.getDateCellValue().toString();
                }
                yield String.valueOf((long) cell.getNumericCellValue());
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            default -> null;
        };
    }

    public void uploadStudentsFromExcel(MultipartFile file) {

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            Role studentRole = roleRepo.findByName("STUDENT")
                    .orElseThrow(() -> new RuntimeException("STUDENT role not found"));

            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // skip header
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String rollNumber = getCellValueAsString(row.getCell(0));
                String name = getCellValueAsString(row.getCell(1));
                String email = getCellValueAsString(row.getCell(2));

                if (rollNumber == null || rollNumber.isBlank()
                        || name == null || name.isBlank()) {
                    continue;
                }

                if (studentRepo.findByRollNumber(rollNumber).isPresent()) {
                    continue;
                }

                Students s = new Students();
                s.setRollNumber(rollNumber);
                s.setName(name);
                s.setEmail(email);
                s.setPassword(encoder.encode(rollNumber));
                s.setEnabled(true);
                s.setRole(studentRole);

                studentRepo.save(s);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to process Excel file", e);
        }
    }


}
