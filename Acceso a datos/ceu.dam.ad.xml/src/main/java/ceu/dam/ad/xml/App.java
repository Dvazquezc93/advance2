package ceu.dam.ad.xml;

import java.util.ArrayList;
import java.util.List;

import ceu.dam.ad.xml.excception.EquipoXMLException;
import ceu.dam.ad.xml.model.Equipo;
import ceu.dam.ad.xml.model.Jugador;
import ceu.dam.ad.xml.service.EquipoXMLService;

public class App {
	public static void main(String[] args) {
		List<Equipo> lista = new ArrayList<>();
		Equipo e1 = new Equipo(1L, "Betis", new ArrayList<Jugador>());
		for (int i = 1; i <= 3; i++) {
			e1.getJugadores().add( new Jugador(i*10, "Jugador " + i));
		}
		Equipo e2 = new Equipo(2L, "Sevilla", new ArrayList<Jugador>());
		for (int i = 1; i <= 3; i++) {
			e2.getJugadores().add( new Jugador(i*2, "Blas " + i));
		}
		lista.add(e1);
		lista.add(e2);
		EquipoXMLService service = new EquipoXMLService();
		try {
			service.writeXmlFromList(lista, "C:\\Users\\daniel.vazquez1\\Documents\\GitHub\\advance2\\Acceso a datos\\ejemplo.xml");
			System.out.println(service.readXmlFromList("C:\\Users\\daniel.vazquez1\\Documents\\GitHub\\advance2\\Acceso a datos\\ejemplo.xml"));
			System.out.println("hecho");
		} catch (EquipoXMLException e) {
			e.printStackTrace();
		}
	
	}

}
