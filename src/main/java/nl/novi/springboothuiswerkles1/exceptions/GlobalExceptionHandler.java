package nl.novi.springboothuiswerkles1.exceptions;
import nl.novi.springboothuiswerkles1.dto.ErrorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleValidationError(MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult().getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        ErrorDTO errorDTO = new ErrorDTO(
                "VALIDATION_ERROR",
                null,
                "Validation failed",
                errors
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDTO);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorDTO> handleParameterError (MissingServletRequestParameterException exception){
            ErrorDTO errors = new ErrorDTO(
                    "MISSING_PARAMETER",
                    exception.getParameterName(),
                    "There is a missing parameter",
                    null

            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDTO> handleTypeMismatchException(MethodArgumentTypeMismatchException exception){
        ErrorDTO errors = new ErrorDTO(
                "TYPE_MISMATCH",
                exception.getName(),
                "Invalid value. Must be a number",
                null
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }



}
