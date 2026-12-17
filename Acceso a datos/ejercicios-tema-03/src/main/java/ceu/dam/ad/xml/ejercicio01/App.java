package ceu.dam.ad.xml.ejercicio01;

import java.util.List;

import ceu.dam.ad.xml.ejercicio01.exceptions.XMLExportException;
import ceu.dam.ad.xml.ejercicio01.exceptions.XMLImportException;
import ceu.dam.ad.xml.ejercicio01.modelo.Libro;
import ceu.dam.ad.xml.ejercicio01.service.Ejercicio01ServiceImpl;

public class App {
	public static void main(String[] args) {
		List<Libro> lista = Libro.createRandomList(4);
		
		 Ejercicio01ServiceImpl service = new Ejercicio01ServiceImpl();
		try {
			//service.exportXML(lista, "C:\\Users\\daniel.vazquez1\\Documents\\GitHub\\advance2\\Acceso a datos\\ejemploLibro.xml");
			System.out.println(service.importXML("C:\\Users\\daniel.vazquez1\\Documents\\GitHub\\advance2\\Acceso a datos\\ejemploLibro.xml"));
			System.out.println("hecho");
		} catch ( XMLImportException e) {
			e.printStackTrace();
		}
	
	}

}
