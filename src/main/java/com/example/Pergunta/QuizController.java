package com.example.Pergunta;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/quiz")
@SessionAttributes("usuario") // guarda o nome do usuário na sessão
public class QuizController {

    @Autowired
    private QuizService quizService;

    // Tela inicial para digitar o nome
    @GetMapping("/inicio")
    public String inicio() {
        return "inicio"; // template inicio.html
    }

    @PostMapping("/iniciar")
    public String iniciar(@RequestParam String nome, Model model) {
        model.addAttribute("usuario", nome);
        model.addAttribute("pergunta", quizService.getPerguntaAtual());
        return "pergunta";
    }

    // Exibir pergunta atual
    @GetMapping
    public String pergunta(Model model,
                           @SessionAttribute(value = "usuario", required = false) String usuario) {
        if (usuario == null || usuario.isBlank()) {
            return "redirect:/quiz/inicio"; // se não tem usuário, volta para o início
        }
        model.addAttribute("pergunta", quizService.getPerguntaAtual());
        model.addAttribute("usuario", usuario);
        return "pergunta";
    }

    // Responder pergunta
    @PostMapping("/responder")
    public String responder(@RequestParam int alternativa,
                            Model model,
                            @SessionAttribute(value = "usuario", required = false) String usuario) {

        if (usuario == null || usuario.isBlank()) {
            return "redirect:/quiz/inicio"; // se não tem usuário, volta para o início
        }

        Pergunta atual = quizService.getPerguntaAtual();
        String resultado = quizService.responder(alternativa);

        model.addAttribute("usuario", usuario); // mantém o nome do usuário

        if (resultado.equals("acertou")) {
            model.addAttribute("imagem", atual.getImagemAcerto());
            return "acerto";
        } else if (resultado.equals("errou")) {
            model.addAttribute("imagem", atual.getImagemErro());
            return "erro";
        } else {
            return "fim";
        }
    }
}