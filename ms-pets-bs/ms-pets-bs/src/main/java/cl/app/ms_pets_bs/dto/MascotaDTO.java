package cl.app.ms_pets_bs.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Modelo de datos para transferencia de información de mascotas")
public class MascotaDTO {

    @Schema(description = "ID único de la mascota", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nombre de la mascota", example = "Firulais", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "El nombre de la mascota es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombre;

    @Schema(description = "Tipo de mascota", example = "PERRO", allowableValues = {"PERRO", "GATO"}, requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "El tipo de mascota es obligatorio")
    private TipoMascota tipo;

    @Schema(description = "Raza de la mascota", example = "Golden Retriever", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @Size(max = 100, message = "La raza no puede exceder 100 caracteres")
    private String raza;

    @Schema(description = "Edad de la mascota en años", example = "3", minimum = "0", maximum = "30")
    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 30, message = "La edad no puede exceder 30 años")
    private Integer edad;

    @Schema(description = "Nombre completo del dueño", example = "Juan Pérez", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "El nombre del dueño es obligatorio")
    @Size(max = 150, message = "El nombre del dueño no puede exceder 150 caracteres")
    private String duenoNombre;

    @Schema(description = "Email de contacto del dueño", example = "juan@correo.cl", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "El email del dueño es obligatorio")
    @Email(message = "El email debe tener un formato válido")
    private String duenoEmail;

    @Schema(description = "Teléfono de contacto del dueño", example = "+56912345678")
    @Pattern(regexp = "^[0-9+\\-\\s()]*$", message = "El teléfono solo puede contener números y caracteres especiales")
    private String duenoTelefono;

    @Schema(description = "Fecha y hora de registro de la mascota", example = "2024-01-17T10:30:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime fechaRegistro;

    @Schema(description = "Tipos de mascota disponibles")
    public enum TipoMascota {
        @Schema(description = "Mascota de tipo canino")
        PERRO,

        @Schema(description = "Mascota de tipo felino")
        GATO
    }
}
