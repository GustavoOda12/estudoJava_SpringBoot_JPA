package br.fiap.com.EstudoExame2.controller;

import br.fiap.com.EstudoExame2.dto.VendaDTO;
import br.fiap.com.EstudoExame2.model.Venda;
import br.fiap.com.EstudoExame2.service.VendaService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/venda")
public class VendaController {

    private final VendaService vendaService;

    @PostMapping
    public Venda criarVenda(@RequestBody VendaDTO vendaDTO) {
        return vendaService.criarVenda(vendaDTO);
    }

    @GetMapping
    public List<Venda> listarVendas() {
        return vendaService.listarVendas();
    }

}
