package br.fiap.com.EstudoExame2.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProdutoDTO {
    private String nomeProduto;
    private double precoProduto;
    private int estoqueProduto;
}
