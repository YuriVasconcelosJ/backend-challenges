package br.com.desafiosenha.securepassword.service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;


@Service
public class PasswordService {
    List<String> erros = new ArrayList<>();
    String passwordClean;


    public List<String> validatePassword(String password){
        erros.clear();

        if (password == null || password.isEmpty()) {
            erros.add("Senha vazia ou nula.");
            return erros;
        }

        passwordClean= password.trim();

        verifyLenght(c -> !(passwordClean.length() >=8), "O tamanho da senha é inferior a 8 dígitos");
        verifyLetter(Character::isUpperCase, "Nenhuma letra maiúscula em sua senha.");
        verifyLetter(Character::isLowerCase, "Nenhuma letra minúscula em sua senha.");
        verifyLetter(Character::isDigit, "Nenhuma número em sua senha.");
        verifyLetter(c -> !Character.isLetterOrDigit(c), "Nenhum caractere especial em sua senha.");

        return erros;
    }

    /**
     * Função que vai verificar o tamanho da senha.
     * @param condition Condição que vai ser utilizada para validação.
     * @param messageErro Mensagem que vai ser adicionada na lista.
     */
    private void verifyLenght(Predicate<String> condition, String messageErro) {
        if((condition.test(passwordClean))) {
            erros.add(messageErro);
        }
    }

    /**
     * Percorre asletras da string e verfica se ela é apta a condição.
     * @param condition Condição que vai ser utilizada para validação.
     * @param messageErro Mensagem que vai ser adicionada na lista.
     */
    private void verifyLetter(Predicate<Character> condition, String messageErro) {
        boolean found = false;
        for (char letter : passwordClean.toCharArray()){
            if(condition.test(letter)) {
                found = true;
                break;
            }
        }
        if (!found) {
            erros.add(messageErro);
        }
    }
}
