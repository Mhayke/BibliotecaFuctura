package br.com.fuctura.bibliotecaNoite.dtos;


import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

public class CategoriaDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    @NotNull(message = "O campo NOME é requerido")
    @Length(min = 4, max = 50, message = "O campo NOME deve ter entre 4 e 50 caracteres")
    private String nome;

    @NotNull(message = "O campo DESCRIÇÃO é requerido")
    @Length(min = 5, max = 200, message = "O campo DESCRIÇÃO deve ter entre 5 e 200 caracteres")
    private String descricao;


    public CategoriaDto() {
    }

    public CategoriaDto(Integer id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

}
