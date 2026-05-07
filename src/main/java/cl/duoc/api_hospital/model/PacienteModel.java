package cl.duoc.api_hospital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacienteModel {

    @Id
    @Column
    @GeneratedValue
    private Integer id;

    @Column(nullable = false)
    private String nombres;

    @Column(unique = true, nullable = false, length = 10)
    @NotBlank
    private String run;

    @Column
    @NotBlank
    private String apellidos;

    @Column(nullable = true)
    private Date fecha_nacimiento;

    @Column(unique = true)
    private String correo;

}
