package com.example.Pergunta;

import java.util.List;

public class Pergunta {
    private String enunciado;
    private List<String> alternativas;
    private int respostaCorreta;
    private String imagemAcerto;
    private String imagemErro;

    public Pergunta(String enunciado, List<String> alternativas, int respostaCorreta, String imagemAcerto, String imagemErro) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
        this.imagemAcerto = imagemAcerto;
        this.imagemErro = imagemErro;
    }

    public String getEnunciado() { return enunciado; }
    public List<String> getAlternativas() { return alternativas; }
    public int getRespostaCorreta() { return respostaCorreta; }
    public String getImagemAcerto() { return imagemAcerto; }
    public String getImagemErro() { return imagemErro; }
}