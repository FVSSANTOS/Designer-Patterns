package com.fvss.designerpatterns.service.pagamento;

public interface PagamentoStrategy {

    void pagar(Double valor);
    String getTipo();

}
