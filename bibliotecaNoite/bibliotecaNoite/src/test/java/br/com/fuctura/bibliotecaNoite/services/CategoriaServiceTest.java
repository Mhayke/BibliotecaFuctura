package br.com.fuctura.bibliotecaNoite.services;

import br.com.fuctura.bibliotecaNoite.exceptions.ObjectNotFoundException;
import br.com.fuctura.bibliotecaNoite.models.Categoria;
import br.com.fuctura.bibliotecaNoite.repositories.CategoriaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CategoriaServiceTest {

    @InjectMocks
    private CategoriaService service;

    @Mock
    private CategoriaRepository repository;
    private Categoria categoria;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        categoria = new Categoria(1, "Aventura", "Livros de aventura");
    }

    @Test
    void findById_sucesso() {
        when(repository.findById(1)).thenReturn(Optional.of(categoria));
        Categoria result = service.findById(1);
        assertEquals(categoria, result);
    }

    @Test
    void findById_naoEncontrado() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(ObjectNotFoundException.class, () -> service.findById(1));
    }

    @Test
    void findAll_sucesso() {
        when(repository.findAll()).thenReturn(List.of(categoria));
        List<Categoria> result = service.findAll();
        assertEquals(1, result.size());
    }

    @Test
    void findAll_vazio() {
        when(repository.findAll()).thenReturn(Collections.emptyList());
        assertThrows(ObjectNotFoundException.class, () -> service.findAll());
    }

    @Test
    void save_sucesso() {
        when(repository.findByNomeIgnoreCase(anyString())).thenReturn(Optional.empty());
        when(repository.save(any(Categoria.class))).thenReturn(categoria);
        Categoria result = service.save(categoria);
        assertEquals(categoria, result);
    }

    @Test
    void save_nomeExistente() {
        Categoria existente = new Categoria(2, "Aventura", "Outra");
        when(repository.findByNomeIgnoreCase(anyString())).thenReturn(Optional.of(existente));
        assertThrows(IllegalArgumentException.class, () -> service.save(categoria));
    }

    @Test
    void update_sucesso() {
        when(repository.findById(1)).thenReturn(Optional.of(categoria));
        when(repository.findByNomeIgnoreCase(anyString())).thenReturn(Optional.empty());
        when(repository.save(any(Categoria.class))).thenReturn(categoria);
        Categoria result = service.update(categoria);
        assertEquals(categoria, result);
    }

    @Test
    void update_naoEncontrado() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(ObjectNotFoundException.class, () -> service.update(categoria));
    }

    @Test
    void delete_sucesso() {
        when(repository.findById(1)).thenReturn(Optional.of(categoria));
        categoria.getLivros().clear();
        doNothing().when(repository).deleteById(1);
        assertDoesNotThrow(() -> service.delete(1));
        verify(repository, times(1)).deleteById(1);
    }

    @Test
    void delete_comLivros() {
        when(repository.findById(1)).thenReturn(Optional.of(categoria));
        categoria.getLivros().add(mock(br.com.fuctura.bibliotecaNoite.models.Livro.class));
        assertThrows(DataIntegrityViolationException.class, () -> service.delete(1));
    }

    @Test
    void delete_naoEncontrado() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(ObjectNotFoundException.class, () -> service.delete(1));
    }

    @Test
    void findByNome_sucesso() {
        when(repository.findByNomeIgnoreCaseContaining("Aventura")).thenReturn(Optional.of(categoria));
        Categoria result = service.findByNome("Aventura");
        assertEquals(categoria, result);
    }

    @Test
    void findByNome_naoEncontrado() {
        when(repository.findByNomeIgnoreCaseContaining("Aventura")).thenReturn(Optional.empty());
        assertThrows(ObjectNotFoundException.class, () -> service.findByNome("Aventura"));
    }
}