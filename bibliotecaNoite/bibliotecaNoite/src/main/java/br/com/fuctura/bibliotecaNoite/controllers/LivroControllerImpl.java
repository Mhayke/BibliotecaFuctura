package br.com.fuctura.bibliotecaNoite.controllers;

import br.com.fuctura.bibliotecaNoite.controllers.interfaces.LivroController;
import br.com.fuctura.bibliotecaNoite.dtos.LivroDto;
import br.com.fuctura.bibliotecaNoite.models.Livro;
import br.com.fuctura.bibliotecaNoite.repositories.LivroRepository;
import br.com.fuctura.bibliotecaNoite.services.LivroService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/livro")
public class LivroControllerImpl implements LivroController {

    @Autowired
    private LivroService livroService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/{id}")
    public ResponseEntity<LivroDto> findById(@PathVariable Integer id) {
        Livro livro = livroService.findById(id);
        return ResponseEntity.ok().body(modelMapper.map(livro, LivroDto.class));
    }

    @Override
    @GetMapping
    public ResponseEntity<List<LivroDto>> findAllByCategoria(@RequestParam(value = "categoria", defaultValue = "0") Integer idCategoria) {
        List<Livro> list = livroService.findAllByCategoriaId(idCategoria);
        return ResponseEntity.ok().body(list.stream().map(obj -> modelMapper.map(obj, LivroDto.class))
                                                                            .collect(Collectors.toList()));
    }

    //localhost:8080/livro?categoria=1

    @Override
    @PostMapping
    public ResponseEntity<LivroDto> save(@RequestParam(value = "categoria", defaultValue = "0") Integer idCategoria,
                                         @RequestBody LivroDto livroDto) {
        Livro livro = livroService.save(idCategoria, modelMapper.map(livroDto, Livro.class));
        return ResponseEntity.ok().body(modelMapper.map(livro, LivroDto.class));
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<LivroDto> update(@RequestParam(value = "categoria", defaultValue = "0") Integer idCategoria,
                                           @PathVariable Integer id,
                                           @RequestBody LivroDto livroDto) {
        Livro livro = livroService.update(idCategoria, id, modelMapper.map(livroDto, Livro.class));
        return ResponseEntity.ok().body(modelMapper.map(livro, LivroDto.class));
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(Integer id) {
        livroService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

