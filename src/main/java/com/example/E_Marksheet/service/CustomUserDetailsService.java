package com.example.E_Marksheet.service;

import com.example.E_Marksheet.model.Faculty;
import com.example.E_Marksheet.model.Students;
import com.example.E_Marksheet.repository.FacultyRepository;
import com.example.E_Marksheet.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

//import org.springframework.beans.factory.annotation.Autowired;
//
//
//
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
//
//    private final StudentRepository studentRepo;
//    private final FacultyRepository facultyRepo;
//
//    @Autowired
//    public CustomUserDetailsService(StudentRepository studentRepo, FacultyRepository facultyRepo) {
//        this.studentRepo = studentRepo;
//        this.facultyRepo = facultyRepo;
//    }
//
//    /**
//     * Loads user by username where username is expected to be:
//     *  - student's rollNumber OR
//     *  - faculty's employeeId
//     *
//     * This method also supports fallback to email (student or faculty) if needed.
//     */
//    @Override
//    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
//
//        // 1) Try student by rollNumber
//        Students student = studentRepo.findByRollNumber(identifier).orElse(null);
//        if (student != null) {
//            return org.springframework.security.core.userdetails.User
//                    .withUsername(student.getRollNumber())
//                    .password(student.getPassword())
//                    .roles(student.getRole() != null ? student.getRole().getName() : "STUDENT")
//                    .disabled(!student.isEnabled())
//                    .build();
//        }
//
//        // 2) Try faculty by employeeId
//        Faculty faculty = facultyRepo.findByEmployeeId(identifier).orElse(null);
//        if (faculty != null) {
//            // use employeeId as username
//            String username = faculty.getEmployeeId() != null ? faculty.getEmployeeId() : faculty.getEmail();
//            return org.springframework.security.core.userdetails.User
//                    .withUsername(username)
//                    .password(faculty.getPassword())
//                    .roles(faculty.getRole() != null ? faculty.getRole().getName() : "FACULTY")
//                    .disabled(!faculty.isEnabled())
//                    .build();
//        }
//
//        // 3) Fallback: try student by email
//        student = studentRepo.findByEmail(identifier).orElse(null);
//        if (student != null) {
//            return org.springframework.security.core.userdetails.User
//                    .withUsername(student.getRollNumber()) // still return rollNumber as username
//                    .password(student.getPassword())
//                    .roles(student.getRole() != null ? student.getRole().getName() : "STUDENT")
//                    .disabled(!student.isEnabled())
//                    .build();
//        }
//
//        // 4) Fallback: try faculty by email
//        faculty = facultyRepo.findByEmail(identifier).orElse(null);
//        if (faculty != null) {
//            String username = faculty.getEmployeeId() != null ? faculty.getEmployeeId() : faculty.getEmail();
//            return org.springframework.security.core.userdetails.User
//                    .withUsername(username)
//                    .password(faculty.getPassword())
//                    .roles(faculty.getRole() != null ? faculty.getRole().getName() : "FACULTY")
//                    .disabled(!faculty.isEnabled())
//                    .build();
//        }
//
//        throw new UsernameNotFoundException("User not found with identifier: " + identifier);
//    }
//}
//

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final StudentRepository studentRepo;
    private final FacultyRepository facultyRepo;

    @Autowired
    public CustomUserDetailsService(StudentRepository studentRepo,
                                    FacultyRepository facultyRepo) {
        this.studentRepo = studentRepo;
        this.facultyRepo = facultyRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String identifier)
            throws UsernameNotFoundException {

        // 1️⃣ STUDENT by roll number
        Students student = studentRepo.findByRollNumber(identifier).orElse(null);
        if (student != null) {
            return org.springframework.security.core.userdetails.User
                    .withUsername(student.getRollNumber())
                    .password(student.getPassword())
                    .roles(
                            student.getRole() != null
                                    ? student.getRole().getName()
                                    : "STUDENT"
                    )
                    .disabled(!student.isEnabled())
                    .build();
        }

        // 2️⃣ FACULTY / ADMIN by employeeId
        Faculty faculty = facultyRepo.findByEmployeeId(identifier).orElse(null);
        if (faculty != null) {
            String username =
                    faculty.getEmployeeId() != null
                            ? faculty.getEmployeeId()
                            : faculty.getEmail();

            return org.springframework.security.core.userdetails.User
                    .withUsername(username)
                    .password(faculty.getPassword())
                    .roles(
                            faculty.isAdmin()                       // ⭐ FIX
                                    ? "ADMIN"                            // ⭐ FIX
                                    : faculty.getRole() != null
                                    ? faculty.getRole().getName()
                                    : "FACULTY"
                    )
                    .disabled(!faculty.isEnabled())
                    .build();
        }

        // 3️⃣ STUDENT by email
        student = studentRepo.findByEmail(identifier).orElse(null);
        if (student != null) {
            return org.springframework.security.core.userdetails.User
                    .withUsername(student.getRollNumber())
                    .password(student.getPassword())
                    .roles(
                            student.getRole() != null
                                    ? student.getRole().getName()
                                    : "STUDENT"
                    )
                    .disabled(!student.isEnabled())
                    .build();
        }

        // 4️⃣ FACULTY / ADMIN by email
        faculty = facultyRepo.findByEmail(identifier).orElse(null);
        if (faculty != null) {
            String username =
                    faculty.getEmployeeId() != null
                            ? faculty.getEmployeeId()
                            : faculty.getEmail();

            return org.springframework.security.core.userdetails.User
                    .withUsername(username)
                    .password(faculty.getPassword())
                    .roles(
                            faculty.isAdmin()                       // ⭐ FIX
                                    ? "ADMIN"                            // ⭐ FIX
                                    : faculty.getRole() != null
                                    ? faculty.getRole().getName()
                                    : "FACULTY"
                    )
                    .disabled(!faculty.isEnabled())
                    .build();
        }

        throw new UsernameNotFoundException(
                "User not found with identifier: " + identifier);
    }
}
