package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.example.demo.model.Casco;

public class CascoTest {
    
    private Casco casco;

    @BeforeEach
    public void setUp() {
        casco = new Casco();
    }


    @Test
    @DisplayName("Comprueba que el id se obtiene correctamente")
    public void id_getId_Correcto() {
        // Arrange
        long id = 1;
        casco.setId(id);
        
        // Act
        long id_obtained = casco.getId();

        // Assert
        assertEquals(id, id_obtained);   
    }

    @DisplayName("Comprueba que el nivel de bateria se obtiene correctamente")
    @Test
    public void nivelBateria_getNivelBateria_Correcto() {
        // Arrange
        String nivelBateria = "Alto";
        casco.setNivelBateria(nivelBateria);
        
        // Act
        String nivelBateria_obtained = casco.getNivelBateria();
        // Assert
        assertEquals(nivelBateria, nivelBateria_obtained);   
    }

    @DisplayName("Comprueba que el estado de conexion se obtiene correctamente")
    @Test   
    public void estadoConexion_isEstadoConexion_Correcto() {
        // Arrange
        boolean estadoConexion = true;
        casco.setEstadoConexion(estadoConexion);
        
        // Act
        boolean estadoConexion_obtained = casco.isEstadoConexion();
        // Assert
        assertEquals(estadoConexion, estadoConexion_obtained);   
    }   
    
}