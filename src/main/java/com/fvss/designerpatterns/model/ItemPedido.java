package com.fvss.designerpatterns.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column
    private String nome;
    @Column
    private Integer quantidade;
    @Column
    private Double precoUnitario;

    public Double getTotal() {
        return this.quantidade * this.precoUnitario;
    }
}
