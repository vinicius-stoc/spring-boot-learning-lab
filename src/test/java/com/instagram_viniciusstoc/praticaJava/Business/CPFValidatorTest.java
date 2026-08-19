package com.instagram_viniciusstoc.praticaJava.Business;

import com.instagram_viniciusstoc.praticaJava.cpfvalidator.CPFValidatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CPFValidatorServiceTest {



    private CPFValidatorService cpfValidatorService;

    @BeforeEach
    void setUp() {
        // Instancia o serviço antes de cada teste para garantir um estado limpo
        cpfValidatorService = new CPFValidatorService();
    }

    @Test
    void validaGetCPF_CpfNaoCadastrado_DeveRetornarNotFound() {
        ResponseEntity<String> response = cpfValidatorService.validaGetCPF();

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Nenhum CPF válido cadastrado!", response.getBody());
    }

    @Test
    void validaGetCPF_CpfCadastrado_DeveRetornarOk() {
        // Preparação: Insere um CPF válido primeiro
        cpfValidatorService.validaInputCPF("11144477735");

        ResponseEntity<String> response = cpfValidatorService.validaGetCPF();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("CPF Ativo: 11144477735"));
    }

    @Test
    void validaInputCPF_CpfValidoComMascara_DeveRetornarCreated() {
        String cpfValido = "111.444.777-35";

        ResponseEntity<String> response = cpfValidatorService.validaInputCPF(cpfValido);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("CPF válido e salvo: " + cpfValido, response.getBody());
    }

    @Test
    void validaInputCPF_CpfValidoSemMascara_DeveRetornarCreated() {
        String cpfValido = "11144477735";

        ResponseEntity<String> response = cpfValidatorService.validaInputCPF(cpfValido);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("CPF válido e salvo: " + cpfValido, response.getBody());
    }

    @Test
    void validaInputCPF_TamanhoInvalido_DeveRetornarBadRequest() {
        String cpfInvalido = "123456789"; // Menos de 11 dígitos

        ResponseEntity<String> response = cpfValidatorService.validaInputCPF(cpfInvalido);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertTrue(response.getBody().contains("Erro: CPF Inválido"));
    }

    @Test
    void validaInputCPF_DigitosRepetidos_DeveRetornarBadRequest() {
        String cpfInvalido = "222.222.222-22";

        ResponseEntity<String> response = cpfValidatorService.validaInputCPF(cpfInvalido);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    void validaInputCPF_DigitoVerificadorInvalido_DeveRetornarBadRequest() {
        String cpfInvalido = "111.444.777-36"; // Dígito verificador alterado para forçar falha matemática

        ResponseEntity<String> response = cpfValidatorService.validaInputCPF(cpfInvalido);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
}