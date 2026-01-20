package com.fvss.designerpatterns.service.pagamento;

import org.springframework.stereotype.Component;

@Component
public class BoletoPagamento implements  PagamentoStrategy{

    @Override
    public void pagar(Double valor) {
        System.out.println("Boleto gerado no valor de R$ " + valor);
    }

    @Override
    public String getTipo() {
        return "boleto";
    }
}
