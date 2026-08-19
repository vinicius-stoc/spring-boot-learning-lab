package com.instagram_viniciusstoc.praticaJava.controllers;


import com.instagram_viniciusstoc.praticaJava.cpfvalidator.CPFValidatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/cpf")
public class RestControllerCPF {

    private final CPFValidatorService cpfValidatorService;


    public RestControllerCPF(CPFValidatorService cpfValidatorService) {
        this.cpfValidatorService = cpfValidatorService;
    }


    @GetMapping
    public ResponseEntity<String> consultaCPF(){
        return cpfValidatorService.validaGetCPF();
    }


    @PostMapping
    public ResponseEntity<String> recebeCPF(@RequestBody String cpf) {
        return cpfValidatorService.validaInputCPF(cpf);
    }
}
