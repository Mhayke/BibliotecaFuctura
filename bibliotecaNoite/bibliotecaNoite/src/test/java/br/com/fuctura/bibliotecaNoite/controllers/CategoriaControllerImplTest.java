package br.com.fuctura.bibliotecaNoite.controllers;

import br.com.fuctura.bibliotecaNoite.dtos.CategoriaDto;
import br.com.fuctura.bibliotecaNoite.models.Categoria;
import br.com.fuctura.bibliotecaNoite.services.CategoriaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CategoriaControllerImplTest {

    @InjectMocks
    private CategoriaControllerImpl controller;

    @Mock
    private CategoriaService categoriaService;

    @Mock
    private ModelMapper modelMapper;

    private Categoria categoria;
    private CategoriaDto categoriaDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        categoria = new Categoria();
        categoria.setId(1);
        categoria.setNome("Aventura");
        categoria.setDescricao("Livros de aventura");
        categoriaDto = new CategoriaDto(1, "Aventura", "Livros de aventura");
    }

    @Test
    void findById() {

        when(categoriaService.findById(1)).thenReturn(categoria);
        when(modelMapper.map(categoria, CategoriaDto.class)).thenReturn(categoriaDto);

        ResponseEntity<CategoriaDto> response = controller.findById(1);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(categoriaDto, response.getBody());
        assertEquals("Aventura", response.getBody().getNome());

        verify(categoriaService, times(1)).findById(1);

    }

    @Test
    void findAll() {
        when(categoriaService.findAll()).thenReturn(Arrays.asList(categoria));
        when(modelMapper.map(categoria, CategoriaDto.class)).thenReturn(categoriaDto);

        ResponseEntity<List<CategoriaDto>> response = controller.findAll();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals(categoriaDto, response.getBody().get(0));
    }

    @Test
    void findByNome() {
        when(categoriaService.findByNome("Aventura")).thenReturn(categoria);
        when(modelMapper.map(categoria, CategoriaDto.class)).thenReturn(categoriaDto);

        ResponseEntity<CategoriaDto> response = controller.findByNome("Aventura");

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(categoriaDto, response.getBody());
    }

    @Test
    void save() {
        when(modelMapper.map(categoriaDto, Categoria.class)).thenReturn(categoria);
        when(categoriaService.save(categoria)).thenReturn(categoria);
        when(modelMapper.map(categoria, CategoriaDto.class)).thenReturn(categoriaDto);
        ResponseEntity<CategoriaDto> response = controller.save(categoriaDto);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(categoriaDto, response.getBody());
    }

    @Test
    void update() {
        when(modelMapper.map(categoriaDto, Categoria.class)).thenReturn(categoria);
        when(categoriaService.update(categoria)).thenReturn(categoria);
        when(modelMapper.map(categoria, CategoriaDto.class)).thenReturn(categoriaDto);
        ResponseEntity<CategoriaDto> response = controller.update(1, categoriaDto);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(categoriaDto, response.getBody());
    }

    @Test
    void delete() {
        doNothing().when(categoriaService).delete(1);
        ResponseEntity<Void> response = controller.delete(1);
        assertEquals(204, response.getStatusCodeValue());
        verify(categoriaService, times(1)).delete(1);
    }
}