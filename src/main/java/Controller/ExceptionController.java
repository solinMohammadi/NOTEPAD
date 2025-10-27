package Controller;


import DTO.ExceptionDTO;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class ExceptionController {
    private final MessageSourceAccessor messageSource;
    public ExceptionController(MessageSourceAccessor messageSource) {
        this.messageSource = messageSource;
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        List<ExceptionDTO> exceptionDtos = ex.getBindingResult()
                .getFieldErrors().stream()
                .map(error -> new ExceptionDTO(error.getField(), messageSource.getMessage(error.getDefaultMessage())))
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exceptionDtos);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<List<Object>> handleRuntimeException(RuntimeException ex) {
        ExceptionDTO exceptionDtos = new ExceptionDTO("error",messageSource.getMessage(ex.getMessage()));
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Arrays.asList(exceptionDtos));
    }

}
