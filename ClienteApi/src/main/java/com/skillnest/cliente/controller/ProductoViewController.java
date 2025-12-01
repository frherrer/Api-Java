package com.skillnest.cliente.controller;

import com.skillnest.cliente.service.ApiClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductoViewController {

	@Autowired
	private ApiClienteService apiClienteService;

	@GetMapping("/ver-productos")
	public String verProductos(Model model) {

		model.addAttribute("productos", apiClienteService.obtenerProductosConToken());

		return "productos";
	}
}
