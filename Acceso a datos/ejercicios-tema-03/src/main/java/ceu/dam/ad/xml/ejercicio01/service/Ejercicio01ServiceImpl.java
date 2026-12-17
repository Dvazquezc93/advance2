package ceu.dam.ad.xml.ejercicio01.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import ceu.dam.ad.xml.ejercicio01.exceptions.XMLExportException;
import ceu.dam.ad.xml.ejercicio01.exceptions.XMLImportException;
import ceu.dam.ad.xml.ejercicio01.modelo.Edicion;
import ceu.dam.ad.xml.ejercicio01.modelo.Libro;

public class Ejercicio01ServiceImpl implements Ejercicio01Service {

	@Override
	public void exportXML(List<Libro> libros, String pathFile) throws XMLExportException {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document xml = builder.newDocument();// importar de dom
			Element librosTag = xml.createElement("libros");
			xml.appendChild(librosTag);

			for (Libro libro : libros) {
				Element libroTag = xml.createElement("libro");
				librosTag.appendChild(libroTag);
				libroTag.setAttribute("isbn", libro.getIsbn().toString());

				Element tituloTag = xml.createElement("titulo");
				libroTag.appendChild(tituloTag);
				tituloTag.setTextContent(libro.getTitulo());

				Element autoresTag = xml.createElement("autores");
				libroTag.appendChild(autoresTag);
				for (String autor : libro.getAutores()) {
					Element autorTag = xml.createElement("autor");
					autoresTag.appendChild(autorTag);
					autorTag.setTextContent(autor);

				}
				Element edicionesTag = xml.createElement("ediciones");
				libroTag.appendChild(edicionesTag);
				for (Edicion edicion : libro.getEdiciones()) {
					Element edicionTag = xml.createElement("edicion");
					edicionesTag.appendChild(edicionTag);

					Element añoTag = xml.createElement("año");
					edicionTag.appendChild(añoTag);
					añoTag.setTextContent(edicion.getAño().toString());

					Element editorialTag = xml.createElement("editorial");
					edicionTag.appendChild(editorialTag);
					editorialTag.setTextContent(edicion.getEditorial());
				}
			}

			TransformerFactory transformerfact = TransformerFactory.newInstance();
			Transformer transformer = transformerfact.newTransformer();
			DOMSource source = new DOMSource(xml);
			StreamResult stream = new StreamResult(new File(pathFile));
			transformer.transform(source, stream);
		} catch (Exception e) {
			throw new XMLExportException("Error creando xml", e);
		}
	}

	public List<Libro> importXML(String pathFile) throws XMLImportException {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document xml = builder.parse(new File(pathFile));// importar de dom
			List<Libro> libros = new ArrayList<Libro>();
			Element librosTag = xml.getDocumentElement();
			NodeList listLibrosTag = librosTag.getElementsByTagName("libro");
			for (int i = 0; i < listLibrosTag.getLength(); i++) {
				Element libroTag = (Element) listLibrosTag.item(i);
				Libro libro = new Libro();
				libros.add(libro);
				libro.setIsbn(Integer.valueOf(libroTag.getAttribute("isbn")));
				Element tituloTag = (Element) libroTag.getElementsByTagName("titulo").item(0);
				libro.setTitulo(tituloTag.getTextContent());
				NodeList listAutoresTag = libroTag.getElementsByTagName("autores");
				List<String> autores = new ArrayList<String>();
				libro.setAutores(autores);
				for (int j = 0; j < listAutoresTag.getLength(); j++) {
					Element autorTag = (Element) listAutoresTag.item(j);
					autores.add(autorTag.getTextContent());

				}
				NodeList listEdicionesTag = libroTag.getElementsByTagName("ediciones");
				List<Edicion> ediciones = new ArrayList<Edicion>();
				libro.setEdiciones(ediciones);
				for (int g = 0; g < listEdicionesTag.getLength(); g++) {
					Element edicionTag = (Element) listEdicionesTag.item(g);
					Edicion edicion = new Edicion();
					ediciones.add(edicion);
					Element añoTag = (Element) edicionTag.getElementsByTagName("año").item(0);
					edicion.setAño(Integer.valueOf(añoTag.getTextContent()));
					Element editorialTag = (Element) edicionTag.getElementsByTagName("editorial").item(0);
					edicion.setEditorial(editorialTag.getTextContent());
				}
			}

			return libros;
		} catch (Exception e) {
			throw new XMLImportException("Error leyendo xml", e);
		}
	}

}
