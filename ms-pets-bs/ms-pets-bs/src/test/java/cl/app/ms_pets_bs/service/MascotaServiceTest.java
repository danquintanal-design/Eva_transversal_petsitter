package cl.app.ms_pets_bs.service;

import cl.app.ms_pets_bs.client.MascotaClient;
import cl.app.ms_pets_bs.dto.MascotaDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)  // Activa Mockito
class MascotaServiceTest {

    @Mock
    private MascotaClient mascotaClient;  // Cliente falso (no llama al servidor real)

    @InjectMocks
    private MascotaService mascotaService;  // El servicio que vamos a probar

    private MascotaDTO mascotaPrueba;

    @BeforeEach  // Se ejecuta antes de cada test
    void setUp() {
        // Crear una mascota de ejemplo para usar en todos los tests
        mascotaPrueba = new MascotaDTO(
                1L,
                "Firulais",
                MascotaDTO.TipoMascota.PERRO,
                "Golden Retriever",
                3,
                "Juan Pérez",
                "juan@correo.cl",
                "+56912345678",
                LocalDateTime.now()
        );
    }

    // ========== TEST 1: Obtener todas las mascotas ==========
    @Test
    void debeObtenerTodasLasMascotas() {
        // 1. PREPARAR - Configurar lo que debe devolver el mock
        List<MascotaDTO> listaEsperada = Arrays.asList(
                mascotaPrueba,
                new MascotaDTO(2L, "Michi", MascotaDTO.TipoMascota.GATO, "Siamés",
                        2, "María", "maria@correo.cl", "+56987654321", LocalDateTime.now())
        );

        when(mascotaClient.obtenerTodasLasMascotas()).thenReturn(listaEsperada);

        // 2. EJECUTAR - Llamar al método del servicio
        List<MascotaDTO> resultado = mascotaService.obtenerTodasLasMascotas();

        // 3. VERIFICAR - Comprobar que funciona correctamente
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Firulais", resultado.get(0).getNombre());
        assertEquals("Michi", resultado.get(1).getNombre());

        // Verificar que se llamó al cliente una vez
        verify(mascotaClient, times(1)).obtenerTodasLasMascotas();
    }

    // ========== TEST 2: Obtener mascota por ID ==========
    @Test
    void debeObtenerMascotaPorId() {
        // 1. PREPARAR
        Long idBuscado = 1L;
        when(mascotaClient.obtenerMascotaPorId(idBuscado)).thenReturn(mascotaPrueba);

        // 2. EJECUTAR
        MascotaDTO resultado = mascotaService.obtenerMascotaPorId(idBuscado);

        // 3. VERIFICAR
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Firulais", resultado.getNombre());
        assertEquals(MascotaDTO.TipoMascota.PERRO, resultado.getTipo());

        verify(mascotaClient).obtenerMascotaPorId(idBuscado);
    }

    // ========== TEST 3: Crear mascota ==========
    @Test
    void debeCrearMascota() {
        // 1. PREPARAR
        MascotaDTO nuevaMascota = new MascotaDTO(
                null, "Rex", MascotaDTO.TipoMascota.PERRO, "Pastor Alemán",
                2, "Carlos", "carlos@correo.cl", "+56911223344", null
        );

        MascotaDTO mascotaCreada = new MascotaDTO(
                3L, "Rex", MascotaDTO.TipoMascota.PERRO, "Pastor Alemán",
                2, "Carlos", "carlos@correo.cl", "+56911223344", LocalDateTime.now()
        );

        when(mascotaClient.crearMascota(any(MascotaDTO.class))).thenReturn(mascotaCreada);

        // 2. EJECUTAR
        MascotaDTO resultado = mascotaService.crearMascota(nuevaMascota);

        // 3. VERIFICAR
        assertNotNull(resultado);
        assertNotNull(resultado.getId());
        assertEquals(3L, resultado.getId());
        assertEquals("Rex", resultado.getNombre());
        assertNotNull(resultado.getFechaRegistro());

        verify(mascotaClient).crearMascota(any(MascotaDTO.class));
    }

    // ========== TEST 4: Actualizar mascota ==========
    @Test
    void debeActualizarMascota() {
        // 1. PREPARAR
        Long idActualizar = 1L;
        MascotaDTO mascotaActualizada = new MascotaDTO(
                idActualizar, "Firulais Actualizado", MascotaDTO.TipoMascota.PERRO,
                "Golden Retriever", 4, "Juan Pérez", "juan@correo.cl",
                "+56912345678", LocalDateTime.now()
        );

        when(mascotaClient.actualizarMascota(eq(idActualizar), any(MascotaDTO.class)))
                .thenReturn(mascotaActualizada);

        // 2. EJECUTAR
        MascotaDTO resultado = mascotaService.actualizarMascota(idActualizar, mascotaActualizada);

        // 3. VERIFICAR
        assertNotNull(resultado);
        assertEquals("Firulais Actualizado", resultado.getNombre());
        assertEquals(4, resultado.getEdad());

        verify(mascotaClient).actualizarMascota(eq(idActualizar), any(MascotaDTO.class));
    }

    // ========== TEST 5: Eliminar mascota ==========
    @Test
    void debeEliminarMascota() {
        // 1. PREPARAR
        Long idEliminar = 1L;
        doNothing().when(mascotaClient).eliminarMascota(idEliminar);

        // 2. EJECUTAR
        mascotaService.eliminarMascota(idEliminar);

        // 3. VERIFICAR que se llamó al método
        verify(mascotaClient, times(1)).eliminarMascota(idEliminar);
    }

    // ========== TEST 6: Obtener mascotas por tipo ==========
    @Test
    void debeObtenerMascotasPorTipo() {
        // 1. PREPARAR
        String tipo = "PERRO";
        List<MascotaDTO> perrosEsperados = Arrays.asList(
                mascotaPrueba,
                new MascotaDTO(3L, "Rex", MascotaDTO.TipoMascota.PERRO, "Pastor Alemán",
                        2, "Carlos", "carlos@correo.cl", "+56911223344", LocalDateTime.now())
        );

        when(mascotaClient.obtenerMascotasPorTipo(tipo)).thenReturn(perrosEsperados);

        // 2. EJECUTAR
        List<MascotaDTO> resultado = mascotaService.obtenerMascotasPorTipo(tipo);

        // 3. VERIFICAR
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertTrue(resultado.stream().allMatch(m -> m.getTipo() == MascotaDTO.TipoMascota.PERRO));

        verify(mascotaClient).obtenerMascotasPorTipo(tipo);
    }

    // ========== TEST 7: Lista vacía cuando no hay mascotas ==========
    @Test
    void debeRetornarListaVaciaCuandoNoHayMascotas() {
        // 1. PREPARAR
        when(mascotaClient.obtenerTodasLasMascotas()).thenReturn(Arrays.asList());

        // 2. EJECUTAR
        List<MascotaDTO> resultado = mascotaService.obtenerTodasLasMascotas();

        // 3. VERIFICAR
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        assertEquals(0, resultado.size());

        verify(mascotaClient).obtenerTodasLasMascotas();
    }

    // ========== TEST 8: Excepción cuando mascota no existe ==========
    @Test
    void debeLanzarExcepcionCuandoMascotaNoExiste() {
        // 1. PREPARAR
        Long idInexistente = 999L;
        when(mascotaClient.obtenerMascotaPorId(idInexistente))
                .thenThrow(new RuntimeException("Mascota no encontrada"));

        // 2. EJECUTAR y 3. VERIFICAR
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            mascotaService.obtenerMascotaPorId(idInexistente);
        });

        assertEquals("Mascota no encontrada", exception.getMessage());
        verify(mascotaClient).obtenerMascotaPorId(idInexistente);
    }
}