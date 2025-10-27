package com.infnet.estoque.controller;

import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/estoque")
public class EstoqueController {

    private static final Logger logger = LoggerFactory.getLogger(EstoqueController.class);

    @GetMapping("/verificar")
    public String verificarEstoque(@RequestParam String produtoId) {
        logger.info("Verificando estoque para o produto: {}", produtoId);

        String resposta = "Produto " + produtoId + " está em estoque";

        logger.debug("Resposta enviada: {}", resposta);

        return "Produto " + produtoId + " está em estoque";
    }

    @PostMapping("/atualizar")
    public String atualizarEstoque(@RequestParam String produtoId) {
        logger.info("Atualizando estoque para o produto: {}", produtoId);

        String resposta = "Estoque do produto " + produtoId + " atualizado";

        logger.debug("Estoque atualizado");
        return "Estoque do produto " + produtoId + " atualizado";
    }
}
