package com.example.E_Marksheet.service;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class FaceService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String FACE_API =
            "http://localhost:8000/register-face";

    public void registerMultipleFaces(Long userId,
                                      List<MultipartFile> files) throws Exception {

        if (files == null || files.size() < 3) {
            throw new IllegalArgumentException(
                    "At least 3 face images required"
            );
        }

        MultiValueMap<String, Object> body =
                new LinkedMultiValueMap<>();

        // ✅ MUST MATCH FastAPI
        body.add("userId", userId);

        for (MultipartFile file : files) {
            body.add("files", new ByteArrayResource(file.getBytes()) {
                @Override
                public String getFilename() {
                    return file.getOriginalFilename();
                }
            });
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> request =
                new HttpEntity<>(body, headers);

        restTemplate.postForEntity(
                FACE_API,
                request,
                String.class
        );
    }
}
