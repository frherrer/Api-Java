package com.skillnest.restControllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.skillnest.models.Producto;
import com.skillnest.services.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoRestController {

	@Autowired
	private ProductoService productoService;

	@GetMapping("/listar")
	public List<Producto> listar() {
		return productoService.listarTodos();
	}

	@GetMapping("/{id}")
	public Producto obtener(@PathVariable long id) {
		return productoService.obtener(id);
	}

	@PostMapping
	public Producto crear(@RequestBody Producto producto) {
		return productoService.crear(producto);
	}

	@PutMapping("/{id}")
	public Producto actualizar(@PathVariable long id, @RequestBody Producto producto) {
		return productoService.actualizar(id, producto);
	}

	@DeleteMapping("/{id}")
	public Producto eliminar(@PathVariable long id) {
		return productoService.eliminar(id);
	}
}