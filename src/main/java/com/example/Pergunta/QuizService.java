package com.example.Pergunta;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {
    private List<Pergunta> perguntas;
    private int indiceAtual = 0;

    public QuizService() {
        perguntas = new ArrayList<>();

        perguntas.add(new Pergunta(
                "Qual a capital da França?",
                List.of("Paris", "Roma", "Berlim", "Lisboa"),
                0,
                "/img/acertou.jpg",
                "/img/errou.jpg"
        ));

        perguntas.add(new Pergunta(
                "Quanto é 7 x 8?",
                List.of("54", "56", "58", "60"),
                1,
                "/img/acertou.jpg",
                "/img/errou.jpg"
        ));
    }

    public Pergunta getPerguntaAtual() {
        return perguntas.get(indiceAtual);
    }

    public String responder(int alternativa) {
        Pergunta atual = getPerguntaAtual();
        if (alternativa == atual.getRespostaCorreta()) {
            indiceAtual++;
            if (indiceAtual >= perguntas.size()) {
                indiceAtual = 0;
                return "fim";
            }
            return "acertou";
        } else {
            indiceAtual = 0;
            return "errou";
        }
    }
}