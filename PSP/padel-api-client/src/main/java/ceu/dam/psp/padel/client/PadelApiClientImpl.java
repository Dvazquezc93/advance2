package ceu.dam.psp.padel.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.codec.digest.DigestUtils;

import ceu.dam.psp.padel.dto.JugadorResponseDto;
import ceu.dam.psp.padel.dto.PartidoRequestDto;
import ceu.dam.psp.padel.exceptions.ApiConexionException;
import ceu.dam.psp.padel.exceptions.PadelInvalidDataException;
import ceu.dam.psp.padel.exceptions.PadelNotFoundException;
import tools.jackson.databind.ObjectMapper;

public class PadelApiClientImpl implements PadelApiClient {
	private static String url = "http://localhost:8080/api";
	private String apiKey;
	private HttpClient httpClient;

	public PadelApiClientImpl(String apiKey) {
		this.apiKey = apiKey; // Este apiKey está sin cifrar
		this.httpClient = HttpClient.newHttpClient();
	}

	@Override
	public List<JugadorResponseDto> buscarJugadores(String nivel, int edadMin, int edadMax)
			throws ApiConexionException, PadelNotFoundException {
		try {
			HttpRequest request = HttpRequest
					.newBuilder(URI.create(
							url + "/jugadores/buscar?nivel=" + nivel + "&&edadMin=" + edadMin + "&&edadMax=" + edadMax))
					.header("API-KEY", DigestUtils.sha512Hex(apiKey)).GET().build();

			HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
			System.out.println("Codigo respuesta :" + response.statusCode());
			if (response.statusCode() == 401) {
				throw new ApiConexionException("Fallo de seguridad con la api");
			}
			if (response.statusCode() == 404) {
				throw new PadelNotFoundException(response.body());
			}
			if (response.statusCode() == 500) {
				throw new ApiConexionException(response.body());
			}
			return Arrays.asList(new ObjectMapper().readValue(response.body(), JugadorResponseDto[].class));

		} catch (PadelNotFoundException e) {
			throw e;

		} catch (Exception e) {
			throw new ApiConexionException("Error consultando Api padel", e);
		}
	}

	@Override
	public String crearPartidoDobles(Long idOrganizador, Integer hora)
			throws ApiConexionException, PadelNotFoundException, PadelInvalidDataException {
		try {
			PartidoRequestDto req = new PartidoRequestDto();
			req.setHora(hora);
			req.setIndividuales(false);
			String json = new ObjectMapper().writeValueAsString(req);
			HttpRequest request = HttpRequest.newBuilder(URI.create(url + "/jugadores/" + idOrganizador))
					.header("Content-Type", "application/json").header("API-KEY", DigestUtils.sha512Hex(apiKey))
					.POST(BodyPublishers.ofString(json)).build();

			HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
			System.out.println("Codigo respuesta :" + response.statusCode());
			if (response.statusCode() == 401) {
				throw new ApiConexionException("Fallo de seguridad con la api");
			}
			if (response.statusCode() == 400) {
				throw new PadelInvalidDataException(response.body());
			}
			if (response.statusCode() == 404) {
				throw new PadelInvalidDataException(response.body());
			}
			if (response.statusCode() == 500) {
				throw new PadelNotFoundException(response.body());
			}
			return response.body();
		} catch (PadelNotFoundException | PadelInvalidDataException e) {
			throw e;
		} catch (Exception e) {
			throw new ApiConexionException("Error consultando Api padel", e);
		}

	}

	@Override
	public List<JugadorResponseDto> addJugador(String codigoPartido, Long idJugador)
			throws ApiConexionException, PadelNotFoundException, PadelInvalidDataException {
		HttpRequest request = HttpRequest
				.newBuilder(URI.create(url + "/partidos/" + codigoPartido + "/jugadores/" + idJugador))
				.header("API-KEY", DigestUtils.sha512Hex(apiKey)).PUT(BodyPublishers.noBody()).build();
		try {
			HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
			System.out.println("Codigo respuesta :" + response.statusCode());
			if (response.statusCode() == 401) {
				throw new ApiConexionException("Fallo de seguridad con la api");
			}
			if (response.statusCode() == 400) {
				throw new PadelInvalidDataException(response.body());
			}
			if (response.statusCode() == 404) {
				throw new PadelInvalidDataException(response.body());
			}
			if (response.statusCode() == 500) {
				throw new PadelNotFoundException(response.body());
			}
			return Arrays.asList(new ObjectMapper().readValue(response.body(), JugadorResponseDto[].class));
		} catch (PadelNotFoundException | PadelInvalidDataException e) {
			e.printStackTrace();
			throw new ApiConexionException("Error creando en  Api padel", e);
		} catch (Exception e) {
			throw new ApiConexionException("Error consultando Api padel", e);
		}

	}

}
