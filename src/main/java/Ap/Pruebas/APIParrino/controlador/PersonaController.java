package Ap.Pruebas.APIParrino.controlador;

import Ap.Pruebas.APIParrino.modelo.Persona;
import Ap.Pruebas.APIParrino.servicio.EmailServicio;
import Ap.Pruebas.APIParrino.servicio.PersonaServicio;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/personas") //ruta base pero necesitamos usar  el endpoint que necesitemos= /personas/listar
public class PersonaController {
    @Autowired //actualmente podemos poner final mas que autowired dicen que es mejor
    PersonaServicio personaServicio;

    @Autowired
    EmailServicio emailServicio;

    //si nosotros pusieramos el ("/listar" entrariamos directamente con http://localhost:8080/personas )
    @GetMapping  //("/listar")
    public List<Persona> listar(){
        return personaServicio.listarPersonas();
    }

    @PostMapping("/guardar")
    public Persona guardar(@Valid @RequestBody Persona persona){
        Persona p= personaServicio.guardarPersona(persona) ;
        emailServicio.enviarEmail(
                persona.getEmail(),
                "Registro exitoso , tene un buen dia",
                "Te registraste correctamente "
        );      //cuando se cree el registro y
        return p;
    }

    @PutMapping("/editar/{id}")
    public Persona actualizar( @PathVariable Long id ,  @Valid @RequestBody Persona persona ){
      return personaServicio.actualizarPersona(id,persona);
    };

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){
         personaServicio.eliminarPersona(id);
    }
    


}
