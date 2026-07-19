package com.pettsitter.ms_appointments_bff.service;

import com.pettsitter.ms_appointments_bff.client.CitaClient;
import com.pettsitter.ms_appointments_bff.dto.CitaDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CitaServiceTest {

    @InjectMocks
    private CitaService citaService;

    @Mock
    private CitaClient citaClient;

    @Test
    void obtenerCitaPorId_cuandoExiste_deberiaRetornarCita() {
        CitaDto cita = new CitaDto();
        cita.setId(1L);
        cita.setCuidadorNombre("Daniel");
        cita.setDuracionMinutos(60);

        when(citaClient.obtenerCitaPorId(1L)).thenReturn(cita);

        CitaDto response = citaService.obtenerCitaPorId(1L);

        assertEquals(1L, response.getId());
        assertEquals("Daniel", response.getCuidadorNombre());
        assertEquals(60, response.getDuracionMinutos());
        verify(citaClient).obtenerCitaPorId(1L);
    }

    @Test
    void obtenerTodasLasCitas_deberiaRetornarListaDeCitas() {
        CitaDto cita = new CitaDto();
        cita.setId(1L);
        List<CitaDto> listaMock = Arrays.asList(cita);

        when(citaClient.obtenerTodasLasCitas()).thenReturn(listaMock);

        List<CitaDto> response = citaService.obtenerTodasLasCitas();

        assertNotNull(response);
        assertEquals(1, response.size());
        verify(citaClient).obtenerTodasLasCitas();
    }

    @Test
    void crearCita_deberiaRetornarCitaCreada() {
        CitaDto citaInput = new CitaDto();
        citaInput.setCuidadorNombre("Daniel");

        CitaDto citaCreada = new CitaDto();
        citaCreada.setId(99L);
        citaCreada.setCuidadorNombre("Daniel");

        when(citaClient.crearCita(citaInput)).thenReturn(citaCreada);

        CitaDto response = citaService.crearCita(citaInput);

        assertNotNull(response.getId());
        assertEquals(99L, response.getId());
        assertEquals("Daniel", response.getCuidadorNombre());
        verify(citaClient).crearCita(citaInput);
    }

    @Test
    void eliminarCita_deberiaLlamarAlClienteCorrectamente() {
        doNothing().when(citaClient).eliminarCita(1L);

        citaService.eliminarCita(1L);

        verify(citaClient).eliminarCita(1L);
    }
}