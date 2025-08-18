package br.com.fuctura.bibliotecaNoite.services;

import br.com.fuctura.bibliotecaNoite.exceptions.ObjectNotFoundException;
import br.com.fuctura.bibliotecaNoite.models.Categoria;
import br.com.fuctura.bibliotecaNoite.models.Livro;
import br.com.fuctura.bibliotecaNoite.repositories.LivroRepository;
import br.com.fuctura.bibliotecaNoite.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    
    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private CategoriaService categoriaService;

    public Livro findById(Integer id) {        
        Optional<Livro> livro = livroRepository.findById(id);
        if (livro.isPresent()) {
            return livro.get();
        }      
        throw new ObjectNotFoundException("Livro não encontrada com o id: " + id);
    }

    public List<Livro> findAllByCategoriaId(Integer idCategoria) {
        categoriaService.findById(idCategoria);
        List<Livro> list = livroRepository.findAllByCategoriaId(idCategoria);
        if (list.isEmpty()) {
            System.out.println("Lista vazia");
        }
        return list;
    }

    public Livro save(Integer idCategoria, Livro livro){
        livro.setId(null);
        Categoria categoria = categoriaService.findById(idCategoria);
        livro.setCategoria(categoria);
        return livroRepository.save(livro);
    }

    public Livro update(Integer idCategoria, Integer id, Livro livro) {
        Livro livroExistente = findById(id);

        livroExistente.setAutor(livro.getAutor());
        livroExistente.setTitulo(livro.getTitulo());
        livroExistente.setTexto(livro.getTexto());
        livroExistente.setTamanho(livro.getTamanho());
        Categoria categoria = categoriaService.findById(idCategoria);
        livroExistente.setCategoria(categoria);

        return livroRepository.save(livroExistente);
    }

    public void delete(Integer id) {
        findById(id);
        livroRepository.deleteById(id);
    }
}
