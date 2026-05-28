package br.edu.fema.forum.config.validacao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por interceptar erros de validação da API.
 *
 * Quando algum Form anotado com @Valid falhar,
 * o Spring lança MethodArgumentNotValidException.
 *
 * Esta classe captura essa exceção e transforma o erro
 * em uma resposta JSON mais simples.
 */
@RestControllerAdvice
public class ErroDeValidacaoHandler {

    /**
     * MessageSource é usado para buscar a mensagem de erro
     * de acordo com o idioma/localidade da aplicação.
     */
    @Autowired
    private MessageSource messageSource;

    /**
     * Trata erros de validação.
     *
     * @ResponseStatus(HttpStatus.BAD_REQUEST)
     * faz a API retornar status 400.
     *
     * @ExceptionHandler(MethodArgumentNotValidException.class)
     * indica que este método trata exceções de validação.
     */
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public List<ErroFormularioDto> handle(MethodArgumentNotValidException exception) {

        /*
         * Lista que será devolvida na resposta da API.
         */
        List<ErroFormularioDto> dto = new ArrayList<>();

        /*
         * Pega todos os erros de campo encontrados na validação.
         */
        List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();

        /*
         * Para cada erro, montamos um ErroFormularioDto.
         */
        fieldErrors.forEach(e -> {
            String mensagem = messageSource.getMessage(e, LocaleContextHolder.getLocale());

            ErroFormularioDto erro = new ErroFormularioDto(e.getField(), mensagem);

            dto.add(erro);
        });

        return dto;
    }
}