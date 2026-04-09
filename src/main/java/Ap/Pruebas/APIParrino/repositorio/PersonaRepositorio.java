package Ap.Pruebas.APIParrino.repositorio;

import Ap.Pruebas.APIParrino.modelo.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepositorio extends JpaRepository<Persona,Long> {
}
