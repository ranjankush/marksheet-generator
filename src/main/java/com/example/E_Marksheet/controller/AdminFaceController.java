package com.example.E_Marksheet.controller;

import com.example.E_Marksheet.service.FaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/admin/face")
//@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class AdminFaceController {

    @Autowired
    private FaceService faceService;

    @PostMapping("/register")
    public ResponseEntity<?> registerMultipleFaces(
            @RequestParam Long userId,
            @RequestParam("files") List<MultipartFile> files
    ) throws Exception {

        if (files == null || files.size() < 3) {
            return ResponseEntity.badRequest()
                    .body("At least 3 face images are required");
        }
        
        faceService.registerMultipleFaces(userId, files);
        return ResponseEntity.ok("Faces registered");
    }
}