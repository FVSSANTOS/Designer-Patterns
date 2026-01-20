package com.fvss.designerpatterns.service.pagamento;

import org.springframework.stereotype.Component;

@Component
public class PixPagamento implements PagamentoStrategy{

    @Override
    public void pagar(Double valor) {
        System.out.println("Pagamento realizado via PIX no valor de R$ " + valor);
    }

    @Override
    public String getTipo() {
        return "pix";
    }
}
