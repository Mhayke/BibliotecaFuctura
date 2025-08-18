package br.com.fuctura.bibliotecaNoite.services;

import br.com.fuctura.bibliotecaNoite.exceptions.ObjectNotFoundException;
import br.com.fuctura.bibliotecaNoite.models.Categoria;
import br.com.fuctura.bibliotecaNoite.repositories.CategoriaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Optional;


@Service
public class CategoriaService {

    private static final Logger logger = LoggerFactory.getLogger(CategoriaService.class);

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Categoria findById(Integer id) {
        logger.info("Buscando categoria com id: {}", id);
        Optional<Categoria> cat = categoriaRepository.findById(id);
        if (cat.isPresent()) {
            logger.info("Categoria encontrada: {}", cat.get());
            return cat.get();
        }
        logger.warn("Categoria não encontrada com o id: {}", id);
        throw new ObjectNotFoundException("Categoria não encontrada com o id: " + id);
    }

    public List<Categoria> findAll() {
        List<Categoria> list = categoriaRepository.findAll();
        if (!list.isEmpty()) {
            return list;
        }
        throw new ObjectNotFoundException("Nenhuma categoria encontrada.");
    }

    public Categoria save(Categoria categoria) {
        buscarPorNome(categoria);
        Categoria cat = categoriaRepository.save(categoria);
        return cat;
    }

    public Categoria update(Categoria categoria) {
        findById(categoria.getId());
        buscarPorNome(categoria);
        return categoriaRepository.save(categoria);

    }

    public void delete(Integer id) {
        tratarDelete(id);
        categoriaRepository.deleteById(id);
    }

    public Categoria findByNome(String nome) {
        Optional<Categoria> cat = categoriaRepository.findByNomeIgnoreCaseContaining(nome);
        if (cat.isPresent()) {
            return cat.get();
        }
        throw new ObjectNotFoundException("Categoria não encontrada com este nome: " + nome);
    }

    private void buscarPorNome(Categoria categoria) {
        Optional<Categoria> cat = categoriaRepository.findByNomeIgnoreCase(categoria.getNome());
        if (cat.isPresent() && !cat.get().getId().equals(categoria.getId())) {
            throw new IllegalArgumentException("Categoria já existe com o nome: " + categoria.getNome());
        }
    }

    private void tratarDelete(Integer id) {
        Categoria cat = findById(id);
        if (!cat.getLivros().isEmpty()) {
            throw new DataIntegrityViolationException("Categoria não pode ser deletada, pois possui livros associados.");
        }
    }
}
