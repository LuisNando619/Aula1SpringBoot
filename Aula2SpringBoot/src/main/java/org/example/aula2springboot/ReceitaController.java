package org.example.aula2springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
public class ReceitaController {


    @GetMapping("/boas-vindas")
    public String boasVindas() {
        return "API de receitas da Ana - no Ar!";
    }
    @GetMapping("/destaque")
    public String Destaque() {
        return "Destaques das receitas da Ana!";
    }
    @GetMapping("/receitas")
    public List<receitas> listarReceitas() {
        return List.of(
                        new receitas("Bolo de fubá", "Doce", 50, true),
                        new receitas("Frango grelhado com arroz", "Almoço", 30, false),
                        new receitas("Panqueca de aveia e banana", "Café da manhã", 15, true),
                        new receitas("Curry de lentilha", "Jantar", 40, true),
                        new receitas("Macarrão ao alho e óleo com camarão", "Almoço", 25, false),
                        new receitas("Salada de quinoa com grão-de-bico", "Almoço", 20, true),
                        new receitas("Estrogonofe de frango light", "Jantar", 35, false),
                        new receitas("Brownie de chocolate meio amargo", "Doce", 45, true)
        );
    }
}

