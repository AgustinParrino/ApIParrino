package Ap.Pruebas.APIParrino.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Producto {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;
    @Column
    @Size(min = 3, max = 30, message = "El nombre debe tener entre 3 y 20 caracteres")
    private String nombre;
    @Column

    @Min(value = 5, message = "No puede ingresar un valor tan bajo")
    @Max(value = 1000000000, message = "imposible llegar a ese monto")
    private float precio;
}
//para fechas podemos utilizar @Past (pasado) , @Future .
//para booleanos AssertTrue(significa debe ser true)
