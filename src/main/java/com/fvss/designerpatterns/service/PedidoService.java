package com.fvss.designerpatterns.service;

import com.fvss.designerpatterns.model.ItemPedido;
import com.fvss.designerpatterns.model.Pedido;
import com.fvss.designerpatterns.service.pagamento.PagamentoFactory;
import com.fvss.designerpatterns.service.pagamento.PagamentoStrategy;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class PedidoService {

    @Autowired
    private  PagamentoFactory pagamentoFactory;
    @Autowired
    private Pedido pedido;

    public Pedido processarPedido(String tipoPagamento, List<ItemPedido> itens) {

        for(ItemPedido itemPedido : itens) {
            pedido.adicionarItem(itemPedido);
        }

        Double total = pedido.calcularTotal();

        PagamentoStrategy pagamento = pagamentoFactory.obterPagamento(tipoPagamento);
        pagamento.pagar(total);

        return pedido;
    }
}
