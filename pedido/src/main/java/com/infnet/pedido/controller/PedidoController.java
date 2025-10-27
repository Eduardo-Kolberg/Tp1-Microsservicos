package com.infnet.pedido.controller;

import com.infnet.pedido.service.EstoqueService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/pedido")
public class PedidoController {

    private static final Logger logger = LoggerFactory.getLogger(PedidoController.class);

    private final EstoqueService estoqueService;

    public PedidoController(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    @PostMapping("/criar")
    public Map<String, Object> criarPedido(@RequestParam String produtoId) {
        logger.info("Iniciando criação do pedido para o produto: {}", produtoId);


        logger.info("Chamando serviço de estoque para verificação");
        String verificacao = estoqueService.verificarEstoque(produtoId);
        logger.debug("Resposta do estoque: {}", verificacao);


        String pedidoCriado = "Pedido criado para produto " + produtoId;
        logger.info("Pedido criado com sucesso: {}", pedidoCriado);


        logger.info("Chamando serviço de estoque para atualização");
        String atualizacao = estoqueService.atualizarEstoque(produtoId);
        logger.debug("Resposta de atualização do estoque: {}", atualizacao);

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("verificacao", verificacao);
        resposta.put("pedido", pedidoCriado);
        resposta.put("atualizacao", atualizacao);

        logger.info("Pedido concluído para o produto: {}", produtoId);

        return resposta;
    }
}
