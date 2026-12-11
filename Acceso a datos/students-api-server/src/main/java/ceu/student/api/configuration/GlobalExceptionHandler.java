package ceu.student.api.configuration;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ceu.student.api.exception.StudentDuplicateException;
import ceu.student.api.exception.StudentNotFoundException;
import lombok.extern.log4j.Log4j2;

@Log4j2
@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<String> handle(MethodArgumentNotValidException e){
	 return ResponseEntity.badRequest().body(e.getFieldError().getField() +" :"+e.getFieldError().getDefaultMessage());
 }
@ExceptionHandler(Exception.class)
public ResponseEntity<String> handle(Exception e){
	log.error("Error inesperado en la petición", e);
	 return ResponseEntity.internalServerError().body("Error inesperado en el servidor. Compruebe el log del servidor si tiene acceso. ");
}
@ExceptionHandler(StudentDuplicateException.class)
public ResponseEntity<String> handle(StudentDuplicateException e){
	 return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
}
@ExceptionHandler(StudentNotFoundException.class)
public ResponseEntity<String> handle(StudentNotFoundException e){
	 return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
}
}
