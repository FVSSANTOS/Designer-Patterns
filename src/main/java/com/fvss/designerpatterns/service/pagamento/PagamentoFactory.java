package com.fvss.designerpatterns.service.pagamento;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PagamentoFactory {

    private final Map<String, PagamentoStrategy> estrategias = new HashMap<>();

    public PagamentoFactory(List<PagamentoStrategy> strategies) {
        for (PagamentoStrategy strategy : strategies) {
            estrategias.put(strategy.getTipo(), strategy);
        }
    }

    public PagamentoStrategy obterPagamento(String tipo) {
        PagamentoStrategy strategy = estrategias.get(tipo.toLowerCase());

        if (strategy == null) {
            throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }

        return strategy;
    }
}
