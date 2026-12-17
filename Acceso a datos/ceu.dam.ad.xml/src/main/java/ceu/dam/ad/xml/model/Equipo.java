package ceu.dam.ad.xml.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Equipo {
public Equipo() {
		// TODO Auto-generated constructor stub
	}
private Long id;
private String nombre;
private List<Jugador> jugadores;
}
