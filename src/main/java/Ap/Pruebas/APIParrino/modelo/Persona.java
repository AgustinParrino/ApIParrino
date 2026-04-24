package Ap.Pruebas.APIParrino.modelo;
//agregaremos validaciones y mail
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, max = 20, message = "El nombre debe tener entre 3 y 20 caracteres")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El DNI no puede estar vacío")
    @Pattern(regexp = "\\d{8}", message = "DNI inválido: debe tener exactamente 8 números")
    @Column(nullable = false, unique = true)
    private String dni;

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El email tiene un formato inválido")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "La edad no puede estar vacía")
    @Min(value = 18, message = "Debe ser mayor de edad")
    @Max(value = 100, message = "Edad inválida")
    @Column(nullable = false)
    private Integer edad;


}
