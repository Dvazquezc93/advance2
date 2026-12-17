package ceu.dam.ad.xml.service;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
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

import ceu.dam.ad.xml.excception.EquipoXMLException;
import ceu.dam.ad.xml.model.Equipo;
import ceu.dam.ad.xml.model.Jugador;

public class EquipoXMLService {
	public void writeXmlFromList(List<Equipo> equipos, String filePath) throws EquipoXMLException {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document xml = builder.newDocument();// importar de dom
			Element equiposTag = xml.createElement("equipos");// importar de dom
			xml.appendChild(equiposTag);
			for (Equipo equipo : equipos) {
				Element equipoTag = xml.createElement("equipo");
				equiposTag.appendChild(equipoTag);
				equipoTag.setAttribute("id", equipo.getId().toString());

				Element nombreTag = xml.createElement("nombre");
				equipoTag.appendChild(nombreTag);
				nombreTag.setTextContent(equipo.getNombre());

				Element jugadoresTag = xml.createElement("jugadores");
				equipoTag.appendChild(jugadoresTag);

				for (Jugador jugador : equipo.getJugadores()) {
					Element jugadorTag = xml.createElement("jugador");
					jugadoresTag.appendChild(jugadorTag);

					Element dorsalTag = xml.createElement("dorsal");
					jugadorTag.appendChild(dorsalTag);

					dorsalTag.setTextContent(jugador.getDorsal().toString());

					Element nombreJugadorTag = xml.createElement("nombre");
					jugadorTag.appendChild(nombreJugadorTag);

					nombreJugadorTag.setTextContent(jugador.getNombre());

				}
			}
			TransformerFactory transformerfact = TransformerFactory.newInstance();
			Transformer transformer = transformerfact.newTransformer();
			DOMSource source = new DOMSource(xml);
			StreamResult stream = new StreamResult(new File(filePath));
			transformer.transform(source, stream);
		} catch (Exception e) {
			throw new EquipoXMLException("Error creando xml", e);
		}

	}
	public List<Equipo> readXmlFromList( String filePath) throws EquipoXMLException {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document xml = builder.parse(new File(filePath));// importar de dom
			
			List<Equipo> equipos = new ArrayList<>();
			
			Element EquiposTag =xml.getDocumentElement();
			
			NodeList listEquipoTag =EquiposTag.getElementsByTagName("equipo");
			
			for (int i = 0; i < listEquipoTag.getLength(); i++) {
				Element equipoTag =(Element) listEquipoTag.item(i);
				Equipo equipo = new Equipo();
				equipos.add(equipo);
				
				equipo.setId(Long.valueOf(equipoTag.getAttribute("id")));
				Element nombreTag = (Element) equipoTag.getElementsByTagName("nombre").item(0);
				equipo.setNombre(nombreTag.getTextContent());
				
				Element jugadoresTag = (Element) equipoTag.getElementsByTagName("jugadores").item(0);
				
				List<Jugador> jugadores = new ArrayList<>();
				equipo.setJugadores(jugadores);
				NodeList listJugadorTag = jugadoresTag.getElementsByTagName("jugador");
				for (int j = 0; j < listJugadorTag.getLength(); j++) {
					Element jugadorTag = (Element) listJugadorTag.item(j);
					Jugador jugador = new Jugador();
					jugadores.add(jugador);
					Element dorsalTag = (Element) jugadorTag.getElementsByTagName("dorsal").item(0);
					jugador.setDorsal(Integer.valueOf(dorsalTag.getTextContent()));
					Element nombreJugadorTag = (Element) jugadorTag.getElementsByTagName("nombre").item(0);
					jugador.setNombre(nombreJugadorTag.getTextContent());
				}
			}
			return equipos;
		} catch (Exception e) {
			throw new EquipoXMLException("Error leyendo xml", e);
		}

	}
	

}
