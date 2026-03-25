package br.fiap.com.EstudoExame2.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VendaDTO {
    private String idCliente;
    private String idProduto;
    private int quantidade;
    private double precoUnitario;
    private double totalVenda;
}
