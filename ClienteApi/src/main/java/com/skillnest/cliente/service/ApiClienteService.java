package com.skillnest.cliente.service;

import com.skillnest.cliente.model.Producto;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class ApiClienteService {

	private final String URL_LOGIN = "http://localhost:9090/auth/login";
	private final String URL_PRODUCTOS = "http://localhost:9090/api/productos/listar";

	public List<Producto> obtenerProductosConToken() {

		RestTemplate rest = new RestTemplate();

		// 1) LOGIN PARA OBTENER TOKEN
		HttpHeaders headersLogin = new HttpHeaders();
		headersLogin.setContentType(MediaType.APPLICATION_JSON);

		Map<String, String> credenciales = Map.of("usuario", "admin", "password", "1234");

		HttpEntity<Map<String, String>> loginRequest = new HttpEntity<>(credenciales, headersLogin);

		ResponseEntity<Map> loginResponse = rest.postForEntity(URL_LOGIN, loginRequest, Map.class);

		String token = (String) loginResponse.getBody().get("token");

		// 2) LLAMAR API DE PRODUCTOS CON TOKEN
		HttpHeaders headers = new HttpHeaders();
		headers.set("Authorization", "Bearer " + token);

		HttpEntity<Void> entity = new HttpEntity<>(headers);

		ResponseEntity<Producto[]> productosResponse = rest.exchange(URL_PRODUCTOS, HttpMethod.GET, entity,
				Producto[].class);

		return Arrays.asList(productosResponse.getBody());
	}
}
