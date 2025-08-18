package br.com.fuctura.bibliotecaNoite.controllers.interfaces;

import br.com.fuctura.bibliotecaNoite.dtos.LivroDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface LivroController {
    ResponseEntity<LivroDto> findById(@PathVariable Integer id);
    ResponseEntity<List<LivroDto>> findAllByCategoria(Integer idCategoria);
    ResponseEntity<LivroDto> save(Integer idCategoria, LivroDto livroDto);
    ResponseEntity<LivroDto> update(Integer idCategoria, @PathVariable Integer id, LivroDto livroDto);
    ResponseEntity<Void> delete(@PathVariable Integer id);
}

