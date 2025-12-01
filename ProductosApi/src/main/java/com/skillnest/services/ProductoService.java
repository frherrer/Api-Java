package com.skillnest.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.skillnest.models.Producto;
import com.skillnest.repository.ProductoRepository;

@Service
public class ProductoService {

	@Autowired
	private ProductoRepository repo;

	public List<Producto> listarTodos() {
		return repo.listarTodos();
	}

	public Producto obtener(long id) {
		return repo.obtener(id);
	}

	public Producto crear(Producto p) {
		return repo.crear(p);
	}

	public Producto actualizar(long id, Producto p) {
		return repo.actualizar(id, p);
	}

	public Producto eliminar(long id) {
		return repo.eliminar(id);
	}
}