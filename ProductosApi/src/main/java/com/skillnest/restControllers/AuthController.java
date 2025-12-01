package com.skillnest.restControllers;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.skillnest.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
		String usuario = credenciales.get("usuario");
		String password = credenciales.get("password");

		if (usuario.equals("admin") && password.equals("1234")) {
			String token = jwtUtil.generarToken(usuario);
			return ResponseEntity.ok(Map.of("token", token));
		}

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
	}
}