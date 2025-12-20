package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.example.demo.model.Impacto;
import com.example.demo.model.Usuario;

public class ImpactoTest {
    private Impacto impacto;

    @BeforeEach
    public void setUp() {
        impacto = new Impacto();
    }
       @Test
    @DisplayName("Comprueba que el id se obtiene correctamente")
    public void id_getId_Correcto() {
        // Arrange
        long id = 1;
        impacto.setId(id);
        
        // Act
        long id_obtained = impacto.getId();

        // Assert
        assertEquals(id, id_obtained);   
    }
    @DisplayName("Comprueba que la descripcion se obtiene correctamente")
    @Test
    public void descripcion_getDescripcion_Correcto() {
        // Arrange
        String descripcion = "Impacto fuerte";
        impacto.setDescripcion(descripcion);
        
        // Act
        String descripcion_obtained = impacto.getDescripcion();
        // Assert
        assertEquals(descripcion, descripcion_obtained);   
    }
    @DisplayName("Comprueba que la fecha se obtiene correctamente")
    @Test
    public void fecha_getFecha_Correcto() {
        // Arrange
        String fecha = "2024-06-15";
        impacto.setFecha(fecha);
        
        // Act
        String fecha_obtained = impacto.getFecha();
        // Assert
        assertEquals(fecha, fecha_obtained);   
    }
    @DisplayName("Comprueba que el nivel se obtiene correctamente")
    @Test
    public void nivel_getNivel_Correcto() {
        // Arrange
        int nivel = 5;
        impacto.setNivel(nivel);
        
        // Act
        int nivel_obtained = impacto.getNivel();
        // Assert
        assertEquals(nivel, nivel_obtained);   
    }   
    @DisplayName("Comprueba que el usuario se obtiene correctamente")
    @Test   
    public void usuario_getUsuario_Correcto() {
        // Arrange
        Usuario usuario = new Usuario();
        impacto.setUsuario(usuario);
        
        // Act
        Usuario usuario_obtained = impacto.getUsuario();
        // Assert
        assertEquals(usuario, usuario_obtained);   
    }

}
