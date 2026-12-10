package ceu.dam.ad.orm.practicas.biblioteca.configuration;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ceu.dam.ad.orm.practicas.biblioteca.service.BibliotecaException;
import ceu.dam.ad.orm.practicas.biblioteca.service.NotFoundException;
import lombok.extern.log4j.Log4j2;
@Log4j2
@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(NotFoundException.class)
public ResponseEntity<String> handle(NotFoundException e) {
	return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(e.getMessage());
}
@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<String> handle(MethodArgumentNotValidException e) {
	return ResponseEntity.badRequest().body(e.getFieldError().getField()+" : "+ e.getFieldError().getDefaultMessage());
}
@ExceptionHandler(BibliotecaException.class)
public ResponseEntity<String> handle(BibliotecaException e) {
	return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(e.getMessage());
}

@ExceptionHandler(Exception.class)
public ResponseEntity<String> handle(Exception e) {
	log.error("Error inesperado en la petición. ", e);
	return ResponseEntity.internalServerError().body("Error inesperado en el servidor. consulte el log del servidor si tiene acceso");
}
}
