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

import com.example.demo.model.RepositorioUsuario;
import com.example.demo.model.Usuario;
import com.example.demo.model.UsuarioService;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    RepositorioUsuario repositorioUsuario;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    @DisplayName("Comprueba que se pueden obtener todos los usuarios (lista vacía)")
    public void getAllUsuarios_noUsuarios_obtieneListaVacia() {
        // Arrange
        // Act
        List<Usuario> result = usuarioService.getAllUsuarios();
        int sizeObtained = result.size();

        // Assert
        assertEquals(0, sizeObtained);
        verify(repositorioUsuario).findAll();
    }

    @Test
    @DisplayName("Comprueba que devuelve más de un usuario")
    public void getAllUsuarios_variosUsuarios_obtieneListaNoVacia() {
        // Arrange
        Usuario usuario1 = new Usuario();
        Usuario usuario2 = new Usuario();
        when(repositorioUsuario.findAll()).thenReturn(Arrays.asList(usuario1, usuario2));

        // Act
        List<Usuario> result = usuarioService.getAllUsuarios();
        int sizeObtained = result.size();

        // Assert
        assertEquals(2, sizeObtained);
        verify(repositorioUsuario).findAll();
    }

    @Test
    @DisplayName("Comprueba que se puede obtener un usuario por id")
    public void getUsuario_usuarioExistente_usuarioObtenido() {
        // Arrange
        Usuario usuario = new Usuario();
        Long id = 1L;

        when(repositorioUsuario.getReferenceById(id)).thenReturn(usuario);

        // Act
        Usuario result = usuarioService.getUsuario(id);

        // Assert
        assertEquals(usuario, result);
        verify(repositorioUsuario).getReferenceById(id);
    }

    @Test
    @DisplayName("Comprueba que se puede añadir un usuario")
    public void addUsuario_usuarioNuevo_usuarioAnadido() {
        // Arrange
        Usuario usuario = new Usuario();

        when(repositorioUsuario.saveAndFlush(usuario)).thenReturn(usuario);

        // Act
        Usuario result = usuarioService.addUsuario(usuario);

        // Assert
        assertEquals(usuario, result);
        verify(repositorioUsuario).saveAndFlush(usuario);
    }

    @Test
    @DisplayName("Comprueba que se puede actualizar un usuario existente")
    public void updateUsuario_usuarioExistente_usuarioActualizado() {
        // Arrange
        Long id = 1L;
        
        // El usuario con los datos nuevos que vienen del frontend/controlador
        Usuario usuarioConDatosNuevos = new Usuario();
        usuarioConDatosNuevos.setId(id);
        usuarioConDatosNuevos.setNombre("Nombre Nuevo");
        usuarioConDatosNuevos.setDni("11111111A");
        usuarioConDatosNuevos.setEmail("nuevo@email.com");
        usuarioConDatosNuevos.setRol("ADMIN");

        // El usuario que ya existe en la BBDD (con datos viejos)
        Usuario usuarioEnBBDD = new Usuario();
        usuarioEnBBDD.setId(id);
        usuarioEnBBDD.setNombre("Nombre Viejo");
        
        // Simulamos que al buscar por ID, devuelve el usuario de la BBDD
        when(repositorioUsuario.getReferenceById(id)).thenReturn(usuarioEnBBDD);

        // Act
        usuarioService.updateUsuario(usuarioConDatosNuevos);

        // Assert
        // Verificamos que se buscó el usuario
        verify(repositorioUsuario).getReferenceById(id);
        
        // Verificamos que el usuario de la BBDD se actualizó con los datos nuevos
        assertEquals("Nombre Nuevo", usuarioEnBBDD.getNombre());
        assertEquals("nuevo@email.com", usuarioEnBBDD.getEmail());
        
        // Verificamos que se guardó el usuario de la BBDD modificado
        verify(repositorioUsuario).saveAndFlush(usuarioEnBBDD);
    }

    @Test
    @DisplayName("Comprueba que se puede eliminar un usuario pasando el objeto")
    public void removeUsuario_usuarioProporcionado_llamaDelete() {
        // Arrange
        Usuario usuario = new Usuario();
        
        // Act
        usuarioService.removeUsuario(usuario);

        // Assert
        verify(repositorioUsuario).delete(usuario);
    }

    @Test
    @DisplayName("Comprueba que se puede eliminar un usuario por id")
    public void removeUsuarioID_idProporcionado_llamaDeleteById() {
        // Arrange
        Long id = 1L;

        // Act
        usuarioService.removeUsuarioID(id);

        // Assert
        verify(repositorioUsuario).deleteById(id);
    }
}