
package com.klef.fsad.studentapi;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

 @ExceptionHandler(StudentNotFoundException.class)
 public ResponseEntity<ErrorResponse> handleStudentNotFound(StudentNotFoundException ex){

  ErrorResponse err = new ErrorResponse(
   LocalDateTime.now(),
   ex.getMessage(),
   HttpStatus.NOT_FOUND.value()
  );

  return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
 }

 @ExceptionHandler(InvalidInputException.class)
 public ResponseEntity<ErrorResponse> handleInvalidInput(InvalidInputException ex){

  ErrorResponse err = new ErrorResponse(
   LocalDateTime.now(),
   ex.getMessage(),
   HttpStatus.BAD_REQUEST.value()
  );

  return new ResponseEntity<>(err,HttpStatus.BAD_REQUEST);
 }

}
