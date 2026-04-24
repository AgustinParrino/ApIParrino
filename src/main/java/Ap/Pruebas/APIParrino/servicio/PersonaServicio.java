package Ap.Pruebas.APIParrino.servicio;

import Ap.Pruebas.APIParrino.modelo.Persona;
import Ap.Pruebas.APIParrino.repositorio.PersonaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaServicio implements IPersonaServicio{

    @Autowired
    PersonaRepositorio personaRepo;
    @Override
    public List<Persona> listarPersonas() {
        return  personaRepo.findAll();

    }

    @Override
    public Persona buscarPersoPorId(Long id) {
        return personaRepo.findById(id).orElse(null);
    }

    @Override
    public Persona guardarPersona(Persona persona) {
        return  personaRepo.save(persona);
    }

    @Override
    public Persona actualizarPersona(Long id, Persona persona) {
        Persona existente=personaRepo.findById(id).orElse(null);
        if (existente!= null){
            existente.setNombre(persona.getNombre()) ;
            existente.setEdad(persona.getEdad());
            existente= personaRepo.save(persona);


        }
        return existente;
    }

    @Override
    public void eliminarPersona(Long id) {
        System.out.println("Existe antes: " + personaRepo.existsById(id));

        personaRepo.deleteById(id);

        System.out.println("Existe después: " + personaRepo.existsById(id));
    }
}
