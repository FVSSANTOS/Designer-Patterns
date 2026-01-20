package com.fvss.designerpatterns.controller;

import com.fvss.designerpatterns.model.ItemPedido;
import com.fvss.designerpatterns.model.Pedido;
import com.fvss.designerpatterns.repository.PedidoRepository;
import com.fvss.designerpatterns.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;
    @Autowired
    private PedidoRepository pedidoRepository;

    @PostMapping("/pagar")
    public String pagar(@RequestParam String tipoPagamento, @RequestBody List<ItemPedido> itens) {
        Pedido pedido = pedidoService.processarPedido(tipoPagamento, itens);
        pedidoRepository.save(pedido);
        return "Pedido processado com sucesso!";
    }
}
