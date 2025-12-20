package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.example.demo.model.Usuario;

public class UsuarioTest {
private Usuario usuario;   
    @BeforeEach
    public void setUp() {
        usuario = new Usuario();
    }   
    @Test
    @DisplayName("Comprueba que el id se obtiene correctamente")
    public void id_getId_Correcto() {
        // Arrange
        long id = 1;
        usuario.setId(id);
        
        // Act
        long id_obtained = usuario.getId();

        // Assert
        assertEquals(id, id_obtained);   
    }
    @DisplayName("Comprueba que el nombre se obtiene correctamente")
    @Test
    public void nombre_getNombre_Correcto() {
        // Arrange
        String nombre = "Juan Perez";
        usuario.setNombre(nombre);
        
        // Act
        String nombre_obtained = usuario.getNombre();
        // Assert
        assertEquals(nombre, nombre_obtained);   
    }
    @DisplayName("Comprueba que el email se obtiene correctamente")
    @Test
    public void email_getEmail_Correcto() {
        // Arrange
        String email = "juan.perez@example.com";
        usuario.setEmail(email);
        
        // Act
        String email_obtained = usuario.getEmail();
        // Assert
        assertEquals(email, email_obtained);   
    }
    @DisplayName("Comprueba que el dni se obtiene correctamente")
    @Test
    public void dni_getDni_Correcto() {
        // Arrange
        String dni = "12345678A";
        usuario.setDni(dni);
        
        // Act
        String dni_obtained = usuario.getDni();
        // Assert
        assertEquals(dni, dni_obtained);   
    }
    @DisplayName("Comprueba que el rol se obtiene correctamente")
    @Test   
    public void rol_getRol_Correcto() {
        // Arrange
        String rol = "ADMIN";
        usuario.setRol(rol);
        
        // Act
        String rol_obtained = usuario.getRol();
        // Assert
        assertEquals(rol, rol_obtained);        
    }
    @DisplayName("Comprueba que la lista de impactos se obtiene correctamente")
    @Test
    public void impactos_getImpactos_Correcto() {
        // Arrange
        java.util.List<com.example.demo.model.Impacto> impactos = new java.util.ArrayList<>();
        usuario.setImpactos(impactos);
        
        // Act
        java.util.List<com.example.demo.model.Impacto> impactos_obtained = usuario.getImpactos();
        // Assert
        assertEquals(impactos, impactos_obtained);      
    }

    }