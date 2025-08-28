package utez.edu.mx.medicovirtual.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PacienteResponseDTO {

    private Long id;
    private String nombre;
    private Integer edad;
    private String sintomas;
    private LocalDateTime fechaRegistro;
}
