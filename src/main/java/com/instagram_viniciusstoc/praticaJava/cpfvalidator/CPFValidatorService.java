package com.instagram_viniciusstoc.praticaJava.cpfvalidator;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
public class CPFValidatorService {

    String cpf = null;


    public ResponseEntity<String> validaGetCPF() {
        if (this.cpf == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nenhum CPF válido cadastrado!");
        }
        return ResponseEntity.ok("CPF Ativo: " + cpf);
    }


    public ResponseEntity<String> validaInputCPF(String cpf) {
        if (limpaCPF(cpf)){
            this.cpf = cpf;
            return ResponseEntity.status(HttpStatus.CREATED).body("CPF válido e salvo: " + cpf);
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro: CPF Inválido. O registro não foi aceito: " + cpf);
        }
    }


    private boolean limpaCPF(String cpf) {
        String cpfLimpo = cpf.replace(".", "").replace("-", "");

        if (cpfLimpo.length() != 11 || cpfLimpo.matches("(\\d)\\1{10}")) {
            return false;
        }

        return validaCPF(cpfLimpo);
    }


    private boolean validaCPF(String cpfLimpo){
        // Primeiro Digito verificador e Segundo digito Verificador
        try {
            // Primeiro digito
            int soma = 0;
            int peso = 10;
            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * peso--;
            }
            int resto = 11 - (soma % 11);
            char digito1 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

            // Segundo digito
            soma = 0;
            peso = 11;
            for (int i = 0; i < 10; i++) {
                soma += (cpf.charAt(i) - '0') * peso--;
            }
            resto = 11 - (soma % 11);
            char digito2 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

            return digito1 == cpf.charAt(9) && digito2 == cpf.charAt(10);

        } catch (NumberFormatException e) {
            return false;
        }
    }
}
