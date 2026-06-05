package com.adrian.cadastros.Missoes;

import com.adrian.cadastros.Personagens.PersonagemModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tb_missoes")
public class MissoesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String objetivo;

    private int dificuldade;

    // Uma missão pode ter vários personagens
    @OneToMany(mappedBy = "missoes")
    private List<PersonagemModel> personagem;
}
