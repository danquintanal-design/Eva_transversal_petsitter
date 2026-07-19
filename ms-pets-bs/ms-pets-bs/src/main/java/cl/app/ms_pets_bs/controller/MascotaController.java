package cl.app.ms_pets_bs.controller;

import cl.app.ms_pets_bs.dto.MascotaDTO;
import cl.app.ms_pets_bs.service.MascotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/mascotas")
@Tag(name = "Mascotas", description = "API para gestión de mascotas - Capa de negocio")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @Operation(
            summary = "Obtener todas las mascotas",
            description = "Retorna una lista completa de todas las mascotas registradas en el sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista obtenida exitosamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = MascotaDTO.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor"
            )
    })
    @GetMapping
    public ResponseEntity<List<MascotaDTO>> obtenerTodasLasMascotas() {
        return ResponseEntity.ok(mascotaService.obtenerTodasLasMascotas());
    }

    @Operation(
            summary = "Obtener mascota por ID",
            description = "Retorna los detalles de una mascota específica según su ID"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Mascota encontrada",
                    content = @Content(schema = @Schema(implementation = MascotaDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Mascota no encontrada"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<MascotaDTO> obtenerMascotaPorId(
            @Parameter(description = "ID de la mascota a buscar", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(mascotaService.obtenerMascotaPorId(id));
    }

    @Operation(
            summary = "Crear nueva mascota",
            description = "Registra una nueva mascota en el sistema. Valida reglas de negocio como edad máxima y datos del dueño."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Mascota creada exitosamente",
                    content = @Content(schema = @Schema(implementation = MascotaDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos o no cumplen validaciones de negocio"
            )
    })
    @PostMapping
    public ResponseEntity<MascotaDTO> crearMascota(
            @Parameter(description = "Datos de la mascota a crear", required = true)
            @Valid @RequestBody MascotaDTO mascotaDTO) {
        MascotaDTO mascotaCreada = mascotaService.crearMascota(mascotaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(mascotaCreada);
    }

    @Operation(
            summary = "Actualizar mascota existente",
            description = "Actualiza los datos de una mascota existente"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Mascota actualizada exitosamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Mascota no encontrada"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos"
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<MascotaDTO> actualizarMascota(
            @Parameter(description = "ID de la mascota a actualizar", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nuevos datos de la mascota", required = true)
            @Valid @RequestBody MascotaDTO mascotaDTO) {
        return ResponseEntity.ok(mascotaService.actualizarMascota(id, mascotaDTO));
    }

    @Operation(
            summary = "Eliminar mascota",
            description = "Elimina una mascota del sistema de forma permanente"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Mascota eliminada exitosamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Mascota no encontrada"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMascota(
            @Parameter(description = "ID de la mascota a eliminar", required = true)
            @PathVariable Long id) {
        mascotaService.eliminarMascota(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Obtener mascotas por tipo",
            description = "Filtra y retorna mascotas según su tipo (PERRO o GATO)"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista filtrada obtenida exitosamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Tipo de mascota inválido"
            )
    })
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<MascotaDTO>> obtenerMascotasPorTipo(
            @Parameter(
                    description = "Tipo de mascota a filtrar (PERRO o GATO)",
                    required = true,
                    example = "PERRO"
            )
            @PathVariable String tipo) {
        return ResponseEntity.ok(mascotaService.obtenerMascotasPorTipo(tipo));
    }
}