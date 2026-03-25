package br.fiap.com.EstudoExame2.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClienteDTO {
    private String nomeCliente;
    private String emailCliente;
    private String telefoneCliente;
}
