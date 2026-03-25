package br.fiap.com.EstudoExame2.service;

import br.fiap.com.EstudoExame2.dto.ClienteDTO;
import br.fiap.com.EstudoExame2.model.Cliente;
import br.fiap.com.EstudoExame2.model.Venda;
import br.fiap.com.EstudoExame2.repository.ClienteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@AllArgsConstructor
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente criarCliente(@RequestBody ClienteDTO clienteDTO) {
        Cliente cliente = new Cliente();
        cliente.setNomeCliente(clienteDTO.getNomeCliente());
        cliente.setEmailCliente(clienteDTO.getEmailCliente());
        cliente.setTelefoneCliente(clienteDTO.getTelefoneCliente());
        return clienteRepository.save(cliente);
    }

    public Cliente buscarClientePorId(@PathVariable String id) {
        return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public List<Cliente> buscarClientes() {
        return clienteRepository.findAll();
    }

    public List<Venda> buscarVendasPorCliente(String idCliente) {
        Cliente cliente = buscarClientePorId(idCliente);
        return cliente.getVendas();
    }

}
