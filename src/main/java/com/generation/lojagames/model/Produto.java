package com.generation.lojagames.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    @NotBlank(message = "O atributo nome é obrigatório!")
    @Size(min = 5, max = 50, message = "O atributo nome deve conter no mínimo 05 e no máximo 50 caracteres")
    private String nome;

    @Column(length = 50)
    @NotBlank(message = "O atributo descrição é obrigatório!")
    @Size(min = 5, max = 50, message = "O atributo descrição deve conter no mínimo 05 e no máximo 50 caracteres")
    private String descricao;

    @Column(length = 1000)
    @NotBlank(message = "O atributo foto é obrigatório!")
    @Size(min = 5, max = 10000, message = "O atributo foto deve conter no mínimo 05 e no máximo 50 caracteres")
    private String foto;

    @ManyToOne
    @JoinColumn(name = "categoria_id") // FK no banco
    @JsonIgnoreProperties("produtos") // evita loop infinito
    private Categoria categoria;

    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser positivo")
    private BigDecimal preco;

    @NotNull(message = "O estoque é obrigatório!")
    @Positive(message = "O estoque deve ser maior que zero!")
    private int estoque;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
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

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}

    
}

