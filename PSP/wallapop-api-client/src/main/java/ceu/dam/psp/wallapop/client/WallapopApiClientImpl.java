package ceu.dam.psp.wallapop.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

import ceu.dam.psp.wallapop.dto.AutenUsuarioRequestDto;
import ceu.dam.psp.wallapop.exceptions.ApiConexionException;
import ceu.dam.psp.wallapop.exceptions.NoAutorizadoException;
import ceu.dam.psp.wallapop.exceptions.NoExisteException;
import ceu.dam.psp.wallapop.model.Articulo;
import ceu.dam.psp.wallapop.model.Usuario;
import tools.jackson.databind.ObjectMapper;

public class WallapopApiClientImpl implements WallapopApiClient {
	private String url;
	private HttpClient httpClient;
	private String apiKey;

	public WallapopApiClientImpl() {
		this.apiKey = "ANOMIA";
		this.url = "http://localhost:8080/wallapop";
		this.httpClient = HttpClient.newHttpClient();
	}

	@Override
	public Usuario login(String identificador, String password) throws NoAutorizadoException, ApiConexionException {
		AutenUsuarioRequestDto us = new AutenUsuarioRequestDto();
		us.setIdentificador(identificador);
		us.setContraseña(password);
		String json = new ObjectMapper().writeValueAsString(us);
		HttpRequest request = HttpRequest.newBuilder(URI.create(url + "/login"))
				.header("Content-type", "application/json").header("API-KEY", apiKey)
				.POST(BodyPublishers.ofString(json)).build();
		try {
			HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
			System.out.println("Codigo respuesta :" + response.statusCode());
			if (response.statusCode() >=500) {
				throw new ApiConexionException("Error en el servidor"+ response.body() );
			} 
			if (response.statusCode() ==401) {
				throw new NoAutorizadoException("El usuario o contraseña son incorrectos");
			}
			return new ObjectMapper().readValue(response.body(), Usuario.class);
		} catch (NoAutorizadoException e) {
			throw e;
		} catch (Exception e) {
			throw new ApiConexionException("Error al realizar la petición en  Api Wallapop", e);
		}
	}

	@Override
	public Articulo consultarArticulo(Long codigoArticulo) throws NoExisteException, ApiConexionException {
		HttpRequest request = HttpRequest.newBuilder(URI.create(url + "/articulos/" + codigoArticulo))
				.header("API-KEY", apiKey).GET().build();
		try {
			HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
			System.out.println("Codigo respuesta :" + response.statusCode());
			if (response.statusCode() >=500) {
				throw new ApiConexionException("Error en el servidor"+ response.body() ); 
			} else if (response.statusCode() == 404) {
				throw new NoExisteException("El articulo no existe ");
			}else {
				throw new ApiConexionException("Error  no controlado: "+response.statusCode());
			}
			return new ObjectMapper().readValue(response.body(), Articulo.class);

		} catch (NoExisteException e) {
			throw e;
		} catch (Exception e) {
			throw new ApiConexionException("Error al realizar la petición en  Api Wallapop", e);
		}
	}

}
