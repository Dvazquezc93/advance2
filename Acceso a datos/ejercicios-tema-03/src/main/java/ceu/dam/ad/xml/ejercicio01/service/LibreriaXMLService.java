package ceu.dam.ad.xml.ejercicio01.service;

import java.io.File;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import ceu.dam.ad.xml.ejercicio01.modelo.Edicion;
import ceu.dam.ad.xml.ejercicio01.modelo.Libro;
import ceu.dam.ad.xml.exceptions.XMLExportException;

public class LibreriaXMLService implements Ejercicio01Service {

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
				
				Element tituloTag =xml.createElement("titulo");
				libroTag.appendChild(tituloTag);
				tituloTag.setTextContent(libro.getTitulo());
				
				Element autoresTag =xml.createElement("autores");
				libroTag.appendChild(autoresTag);
				for (String autor : libro.getAutores()) {
					Element autorTag = xml.createElement("autor");
					autoresTag.appendChild(autorTag);
					autorTag.setTextContent(autor);
					
				}
				Element edicionesTag =xml.createElement("ediciones");
				libroTag.appendChild(edicionesTag);
				for (Edicion edicion : libro.getEdiciones()) {
					Element edicionTag =xml.createElement("edicion");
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

	

}
