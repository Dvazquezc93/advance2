package ceu.dam.ad.xml.ejercicio01.service;

import java.util.List;

import ceu.dam.ad.xml.ejercicio01.modelo.Libro;
import ceu.dam.ad.xml.exceptions.XMLExportException;

public interface Ejercicio01Service {

	public void exportXML(List<Libro> libros, String pathFile) throws XMLExportException;

}