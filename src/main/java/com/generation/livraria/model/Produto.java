package com.generation.livraria.model;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	@Column(length = 50) 
	@NotBlank(message = "O atributo titulo é obrigatório") 
	@Size(min = 5, max = 50, message ="O atributo titulo deve conter no minimo 5 e no maximo 50 caracteres")
	private String titulo;
	
	@Column(length = 50) 
	@NotBlank(message = "O atributo autor é obrigatório") 
	@Size(min = 5, max = 50, message ="O atributo nome deve conter no minimo 5 e no maximo 50 caracteres")
    private String autor;
	
	@NotNull(message = "O atributo preço é obrigatório")
    private BigDecimal preco;
	
	@Column(length = 500) 
	@Size(min = 5, max = 500, message ="O atributo decrição deve conter no minimo 5 e no maximo 50 caracteres")
    private String descricao;
	
	@NotBlank(message = "O atributo foto é obrigatório") 
	private String foto;
	
	@ManyToMany
    @JoinTable(
        name = "tb_produto_categoria", // nome da tabela intermediária
        joinColumns = @JoinColumn(name = "produto_id"), // chave estrangeira para Produto
        inverseJoinColumns = @JoinColumn(name = "categoria_id") // chave estrangeira para Categoria
    )
    @JsonIgnoreProperties("produtos") // evita loop no JSON
    private List<Categoria> categorias;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public List<Categoria> getCategorias() {
		return categorias;
	}

	public void setCategorias(List<Categoria> categorias) {
		this.categorias = categorias;
	}

}
