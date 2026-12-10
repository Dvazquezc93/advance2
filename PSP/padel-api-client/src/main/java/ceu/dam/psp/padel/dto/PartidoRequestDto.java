package ceu.dam.psp.padel.dto;

import java.time.LocalDate;

import lombok.Data;
@Data
public class PartidoRequestDto {

	private LocalDate fecha;
	
	private Integer hora;
	
	private Boolean individuales;
}
