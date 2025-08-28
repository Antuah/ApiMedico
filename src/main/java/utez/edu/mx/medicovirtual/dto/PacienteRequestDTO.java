package utez.edu.mx.medicovirtual.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@Schema(description = "Datos necesarios para registrar un nuevo paciente")
public class PacienteRequestDTO {

    @Schema(description = "Nombre completo del paciente", example = "Juan Pérez García")
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Schema(description = "Edad del paciente en años", example = "35", minimum = "1", maximum = "150")
    @NotNull(message = "La edad es obligatoria")
    @Positive(message = "La edad debe ser un número positivo")
    private Integer edad;

    @Schema(description = "Descripción detallada de los síntomas del paciente",
            example = "Dolor de cabeza intenso, fiebre de 38°C, dolor de garganta al tragar")
    @NotBlank(message = "Los síntomas son obligatorios")
    private String sintomas;
}
