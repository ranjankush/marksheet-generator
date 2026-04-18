//package com.example.E_Marksheet.security;
//
//import io.jsonwebtoken.security.Keys;
//
//import java.util.Base64;
//
//public class JwtKeyGenerator {
//    public static void main(String[] args) {
//        var key = Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS512);
//        String base64Key = Base64.getEncoder().encodeToString(key.getEncoded());
//        System.out.println("Generated Key: " + base64Key);
//    }
//
//}
