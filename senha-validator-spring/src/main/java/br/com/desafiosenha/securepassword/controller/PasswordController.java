package br.com.desafiosenha.securepassword.controller;

import org.springframework.web.bind.annotation.RestController;

import br.com.desafiosenha.securepassword.entity.PasswordRequest;
import br.com.desafiosenha.securepassword.service.PasswordService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class PasswordController {
    
    @Autowired
    private PasswordService passwordService;
    
    @PostMapping("validate-password")
    public ResponseEntity<?>  validatePassword(@RequestBody PasswordRequest request) {
        String password = request.getPassword();
        List<String> erros = passwordService.validatePassword(password); 

        if(!erros.isEmpty()) {
            return ResponseEntity.badRequest().body(erros);
        }

        return ResponseEntity.noContent().build(); 
    }
    
}
