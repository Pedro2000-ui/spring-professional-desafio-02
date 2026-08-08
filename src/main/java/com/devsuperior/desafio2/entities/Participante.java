package com.devsuperior.desafio2.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "tb_participante")
public class Participante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String  nome;

    @Column(unique = true)
    private String  email;

    /*
     * Em relacionamentos muitos-para-muitos é comum utilizar Set,
     * pois ele impede elementos duplicados na coleção, refletindo
     * a regra de que um participante não deve estar associado duas vezes
     * à mesma atividade.
     */
    @ManyToMany
    @JoinTable
            (
                    name               = "tb_participante_atividade",
                    joinColumns        = @JoinColumn(name = "participante_id"),
                    inverseJoinColumns = @JoinColumn(name = "atividade_id")
            )
    private Set<Atividade> atividades = new HashSet<>();

    public Participante() {}

    public Participante(Integer id, String nome, String email, Set<Atividade> atividades) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.atividades = atividades;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Atividade> getAtividades() {
        return atividades;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Participante that = (Participante) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
