package ceu.dam.ad.orm.practicas.biblioteca.dto.response;

import java.time.LocalDate;
import java.util.UUID;

import lombok.Data;
@Data
public class CarnetResponseDto {
	private UUID id;
	private LocalDate fechaAlta;
	private LocalDate fechaCaducidad;

}
