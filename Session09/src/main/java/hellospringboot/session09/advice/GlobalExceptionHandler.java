package hellospringboot.session09.advice;

import hellospringboot.session09.dto.ApiResponse;
import hellospringboot.session09.exception.DuplicateResourceException;
import hellospringboot.session09.exception.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>>
    handleValidation(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        ApiResponse<Map<String, String>> response =
                ApiResponse.<Map<String, String>>builder()
                        .status("FAIL")
                        .message("Dữ liệu không hợp lệ")
                        .data(errors)
                        .build();

        return ResponseEntity.badRequest()
                .body(response);
    }
    @ExceptionHandler(
            ResourceNotFoundException.class
    )
    public ResponseEntity<ApiResponse<Void>>
    handleNotFound(
            ResourceNotFoundException ex
    ) {

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .status("FAIL")
                        .message(ex.getMessage())
                        .data(null)
                        .build();

        return ResponseEntity
                .status(404)
                .body(response);
    }
    @ExceptionHandler(
            DuplicateResourceException.class
    )
    public ResponseEntity<ApiResponse<Void>>
    handleDuplicate(
            DuplicateResourceException ex
    ) {

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .status("FAIL")
                        .message(ex.getMessage())
                        .data(null)
                        .build();

        return ResponseEntity
                .status(409)
                .body(response);
    }
}