package com.example.demo;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.model.Casco;
import com.example.demo.model.CascoService;
import com.example.demo.model.RepositorioCasco;

@ExtendWith(MockitoExtension.class)
public class CascoServiceTest {

    @Mock
    RepositorioCasco repositorioCasco;

    @InjectMocks
    private CascoService cascoService;

    @Test
    @DisplayName("Comprueba que se pueden obtener todos los cascos (lista vacía)")
    public void getAllCascos_noCascos_obtieneListaVacia() {
        // Arrange

        // Act
        List<Casco> result = cascoService.getAllCascos();
        int sizeObtained = result.size();

        // Assert
        assertEquals(0, sizeObtained);
        verify(repositorioCasco).findAll();
    }

    @Test
    @DisplayName("Comprueba que devuelve mas de un casco")
    public void getAllCascos_variosCascos_obtieneListaNoVacia() {
        // Arrange
        Casco casco1 = new Casco();
        Casco casco2 = new Casco();
        when(repositorioCasco.findAll()).thenReturn(Arrays.asList(casco1, casco2));

        // Act
        List<Casco> result = cascoService.getAllCascos();
        int sizeObtained = result.size();

        // Assert
        assertEquals(2, sizeObtained);
        verify(repositorioCasco).findAll();
    }

    @Test
    @DisplayName("Comprueba que se puede añadir un casco")
    public void addCasco_cascoNuevo_cascoAnadido() {
        // Arrange
        Casco casco = new Casco();

        when(repositorioCasco.saveAndFlush(casco)).thenReturn(casco);

        // Act
        Casco result = cascoService.addCasco(casco);

        // Assert
        assertEquals(casco, result);
        verify(repositorioCasco).saveAndFlush(casco);
    }
}