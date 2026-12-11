package ceu.dam.ad.orm.practicas.biblioteca.dto.response;

import java.time.LocalDate;

import ceu.dam.ad.orm.practicas.biblioteca.model.Libro;
import ceu.dam.ad.orm.practicas.biblioteca.model.Socio;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
@Data
public class PrestamosActivosResponseDto {
	private Integer anio;
	private Integer numPrestamo;
	private Socio socio;
	private LocalDate fechaPrestamo;
	private LocalDate fechaDevolucion;
}
