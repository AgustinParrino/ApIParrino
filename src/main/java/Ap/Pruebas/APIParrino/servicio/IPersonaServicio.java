package Ap.Pruebas.APIParrino.servicio;

import Ap.Pruebas.APIParrino.modelo.Persona;

import java.util.List;

public interface IPersonaServicio {

    public List<Persona> listarPersonas();

    public Persona buscarPersoPorId(Long id);

    public Persona guardarPersona(Persona persona);

    public Persona actualizarPersona(Long id, Persona persona);

    public void eliminarPersona(Long id );
}
