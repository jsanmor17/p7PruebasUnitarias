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

import com.example.demo.model.Impacto;
import com.example.demo.model.ImpactoService;
import com.example.demo.model.RepositorioImpacto;
import com.example.demo.model.RepositorioUsuario;
import com.example.demo.model.Usuario;

@ExtendWith(MockitoExtension.class)
public class ImpactoServiceTest {

    @Mock
    RepositorioImpacto repositorioImpacto;

    @Mock
    RepositorioUsuario repositorioUsuario;

    @InjectMocks
    private ImpactoService impactoService;

    @Test
    @DisplayName("Comprueba que se pueden obtener todos los impactos (lista vacía)")
    public void getAllImpactos_noImpactos_obtieneListaVacia() {
        // Arrange

        
        // Act
        List<Impacto> result = impactoService.getAllImpactos();
        int sizeObtained = result.size();

        // Assert
        assertEquals(0, sizeObtained);
        verify(repositorioImpacto).findAll();
    }

    @Test
    @DisplayName("Comprueba que devuelve más de un impacto")
    public void getAllImpactos_variosImpactos_obtieneListaNoVacia() {
        // Arrange
        Impacto impacto1 = new Impacto();
        Impacto impacto2 = new Impacto();
        when(repositorioImpacto.findAll()).thenReturn(Arrays.asList(impacto1, impacto2));

        // Act
        List<Impacto> result = impactoService.getAllImpactos();
        int sizeObtained = result.size();

        // Assert
        assertEquals(2, sizeObtained);
        verify(repositorioImpacto).findAll();
    }

    @Test
    @DisplayName("Comprueba que se puede obtener un impacto por id")
    public void getImpacto_impactoExistente_impactoObtenido() {
        // Arrange
        Impacto impacto = new Impacto();
        Long id = 1L;

        when(repositorioImpacto.getReferenceById(id)).thenReturn(impacto);

        // Act
        Impacto result = impactoService.getImpacto(id);

        // Assert
        assertEquals(impacto, result);
        verify(repositorioImpacto).getReferenceById(id);
    }

    @Test
    @DisplayName("Comprueba que se puede añadir un impacto asignándole un usuario")
    public void addImpacto_impactoNuevo_impactoAnadidoConUsuario() {
        // Arrange
        Impacto impacto = new Impacto();
        Usuario usuario = new Usuario();
        Long usuarioId = 10L;

        // Mockeamos la obtención del usuario
        when(repositorioUsuario.getReferenceById(usuarioId)).thenReturn(usuario);
        // Mockeamos el guardado del impacto
        when(repositorioImpacto.saveAndFlush(impacto)).thenReturn(impacto);

        // Act
        Impacto result = impactoService.addImpacto(impacto, usuarioId);

        // Assert
        assertEquals(impacto, result);
        assertEquals(usuario, result.getUsuario()); // Verificamos que se asignó el usuario
        
        verify(repositorioUsuario).getReferenceById(usuarioId);
        verify(repositorioImpacto).saveAndFlush(impacto);
    }

    @Test
    @DisplayName("Comprueba que se puede eliminar un impacto por id")
    public void removeImpactoID_idProporcionado_llamaDelete() {
        // Arrange
        Long id = 1L;

        // Act
        impactoService.removeImpactoID(id);

        // Assert
        verify(repositorioImpacto).deleteById(id);
    }

    @Test
    @DisplayName("Comprueba que se pueden obtener impactos por usuario")
    public void getImpactosPorUsuario_usuarioExistente_devuelveLista() {
        // Arrange
        Long usuarioId = 10L;
        Impacto impacto1 = new Impacto();
        when(repositorioImpacto.findByUsuarioId(usuarioId)).thenReturn(Arrays.asList(impacto1));

        // Act
        List<Impacto> result = impactoService.getImpactosPorUsuario(usuarioId);

        // Assert
        assertEquals(1, result.size());
        verify(repositorioImpacto).findByUsuarioId(usuarioId);
    }
}