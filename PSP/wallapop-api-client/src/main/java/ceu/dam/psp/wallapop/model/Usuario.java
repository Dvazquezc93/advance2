package ceu.dam.psp.wallapop.model;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class Usuario {

	private String identificador;
	private String descripcion;
	private LocalDate fechaAlta;
	private LocalDate fechaUltimoAcceso;
	private List<Articulo> catalogo;

}
