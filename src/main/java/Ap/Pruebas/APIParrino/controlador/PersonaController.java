package Ap.Pruebas.APIParrino.controlador;

import Ap.Pruebas.APIParrino.modelo.Persona;
import Ap.Pruebas.APIParrino.servicio.PersonaServicio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/personas") //ruta base
public class PersonaController {
    @Autowired
    PersonaServicio personaServicio;

    @GetMapping("/listar")
    public List<Persona> listar(){
        return personaServicio.listarPersonas();

    }

    @PostMapping("/guardar")
    public Persona guardar(@RequestBody Persona persona){
        return personaServicio.guardarPersona(persona) ;
    }

    @PutMapping("/editar/{id}")
    public Persona actualizar(@PathVariable Long id , @RequestBody Persona persona ){
      return personaServicio.actualizarPersona(id,persona);
    };

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){
         personaServicio.eliminarPersona(id);
    }





}
