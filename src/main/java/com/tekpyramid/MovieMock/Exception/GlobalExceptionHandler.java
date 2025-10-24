package com.tekpyramid.MovieMock.Exception;

import com.tekpyramid.MovieMock.Response.FailureResponse;
import org.apache.coyote.Adapter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

public class GlobalExceptionHandler {
    @ExceptionHandler(DuplicateRecordException.class)
    public ResponseEntity<FailureResponse> duplicateRecordHandler(DuplicateRecordException exception){
        FailureResponse failureResponse=new FailureResponse();
        failureResponse.setData(null);
        failureResponse.setError(true);
        failureResponse.setHttpStatus(HttpStatus.CONFLICT);
        failureResponse.setMessage(exception.getMessage());

        return ResponseEntity.status(failureResponse.getHttpStatus()).body(failureResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();


        ex.getBindingResult().getFieldErrors().forEach(error -> {
            // field name -> message
            errors.put(error.getField(), "please enter movie name");
        });

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<FailureResponse>generalExceptionHandler(RuntimeException exception){
        FailureResponse failureResponse=new FailureResponse();
        failureResponse.setData(null);
        failureResponse.setError(true);
        failureResponse.setHttpStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        failureResponse.setMessage(exception.getMessage());

        return ResponseEntity.status(failureResponse.getHttpStatus()).body(failureResponse);
    }


}
