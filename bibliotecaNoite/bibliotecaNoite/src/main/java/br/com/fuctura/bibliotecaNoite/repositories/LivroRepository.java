package br.com.fuctura.bibliotecaNoite.repositories;

import br.com.fuctura.bibliotecaNoite.models.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {

//    @Query("SELECT l FROM Livro l WHERE l.categoria.id =:idCategoria")
//    List<Livro> findAllByCategoriaId(@Param(value = "idCategoria") Integer idCategoria);

    List<Livro> findAllByCategoriaId(Integer idCategoria);

}
