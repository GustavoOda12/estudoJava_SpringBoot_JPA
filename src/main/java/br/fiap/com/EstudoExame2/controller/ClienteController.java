package br.fiap.com.EstudoExame2.controller;

import br.fiap.com.EstudoExame2.dto.ClienteDTO;
import br.fiap.com.EstudoExame2.model.Cliente;
import br.fiap.com.EstudoExame2.model.Venda;
import br.fiap.com.EstudoExame2.service.ClienteService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public Cliente criarCliente(@RequestBody ClienteDTO clienteDTO) {
        return clienteService.criarCliente(clienteDTO);
    }

    @GetMapping("/{id}")
    public Cliente buscarClientePorId(@PathVariable String id) {
        return clienteService.buscarClientePorId(id);
    }

    @GetMapping
    public List<Cliente> buscarClientes() {
        return clienteService.buscarClientes();
    }

    @GetMapping("/{id}/venda")
    public List<Venda> buscarVendasPorCliente(@PathVariable String id) {
        return clienteService.buscarVendasPorCliente(id);
    }
}
