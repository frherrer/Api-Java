package com.skillnest.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.skillnest.models.Producto;

@Repository
public class ProductoRepository {

	private List<Producto> productos = new ArrayList<>();
	private long idCounter = 1;

	public ProductoRepository() {
		productos.add(new Producto(idCounter++, "Laptop Lenovo", 2500));
		productos.add(new Producto(idCounter++, "Mouse Logitech", 80));
		productos.add(new Producto(idCounter++, "Teclado Mecánico", 150));
		productos.add(new Producto(idCounter++, "Monitor Samsung 27", 900));
		productos.add(new Producto(idCounter++, "Silla Gamer", 600));
		productos.add(new Producto(idCounter++, "Memoria RAM 16GB", 200));
		productos.add(new Producto(idCounter++, "Disco SSD 1TB", 300));
		productos.add(new Producto(idCounter++, "Impresora HP", 500));
		productos.add(new Producto(idCounter++, "Audífonos Sony", 120));
		productos.add(new Producto(idCounter++, "Webcam HD", 90));
	}

	public List<Producto> listarTodos() {
		return productos;
	}

	public Producto obtener(long id) {
		return productos.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
	}

	public Producto crear(Producto producto) {
		producto.setId(idCounter++);
		productos.add(producto);
		return producto;
	}

	public Producto actualizar(long id, Producto nuevo) {
		Producto p = obtener(id);
		if (p != null) {
			p.setNombre(nuevo.getNombre());
			p.setPrecio(nuevo.getPrecio());
		}
		return p;
	}

	public Producto eliminar(long id) {
		Producto p = obtener(id);
		if (p != null)
			productos.remove(p);
		return p;
	}
}