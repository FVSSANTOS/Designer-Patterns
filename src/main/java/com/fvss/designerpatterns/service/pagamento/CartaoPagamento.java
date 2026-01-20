package com.fvss.designerpatterns.service.pagamento;

import org.springframework.stereotype.Component;

@Component
public class CartaoPagamento implements PagamentoStrategy{

    @Override
    public void pagar(Double valor) {
        System.out.println("Pagamento realizado via Cartão de Crédito no valor de R$ " + valor);
    }

    @Override
    public String getTipo() {
        return "cartao";
    }
}
