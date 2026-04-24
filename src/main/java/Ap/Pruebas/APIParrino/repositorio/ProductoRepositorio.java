package Ap.Pruebas.APIParrino.repositorio;

import Ap.Pruebas.APIParrino.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepositorio extends JpaRepository<Producto,Long> {
}
