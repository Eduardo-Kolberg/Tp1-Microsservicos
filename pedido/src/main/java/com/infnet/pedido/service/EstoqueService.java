package com.infnet.pedido.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EstoqueService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${estoque.url}")
    private String estoqueUrl;

    public String verificarEstoque(String produtoId) {
        String url = estoqueUrl + "/estoque/verificar?produtoId=" + produtoId;
        return restTemplate.getForObject(url, String.class);
    }

    public String atualizarEstoque(String produtoId) {
        String url = estoqueUrl + "/estoque/atualizar?produtoId=" + produtoId;
        return restTemplate.postForObject(url, null, String.class);
    }
}
