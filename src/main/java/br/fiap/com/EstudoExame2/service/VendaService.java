package br.fiap.com.EstudoExame2.service;

import br.fiap.com.EstudoExame2.dto.VendaDTO;
import br.fiap.com.EstudoExame2.model.Cliente;
import br.fiap.com.EstudoExame2.model.Produto;
import br.fiap.com.EstudoExame2.model.Venda;
import br.fiap.com.EstudoExame2.repository.ClienteRepository;
import br.fiap.com.EstudoExame2.repository.ProdutoRepository;
import br.fiap.com.EstudoExame2.repository.VendaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public Venda criarVenda(@RequestBody VendaDTO vendaDTO) {
        LocalDate date = LocalDate.now();
        Cliente buscarClientePorId = clienteRepository.findById(vendaDTO.getIdCliente()).orElseThrow(() -> new RuntimeException("O cliente não foi encontrado"));
        Produto buscarProdutoPorId = produtoRepository.findById(vendaDTO.getIdProduto()).orElseThrow(() -> new RuntimeException("O produto não foi encontrado"));

        if(buscarProdutoPorId.getEstoqueProduto() >= 1) {
            Venda venda = new Venda();
            venda.setQuantidade(vendaDTO.getQuantidade());
            venda.setDataVenda(date);
            venda.setTotalVenda(vendaDTO.getTotalVenda());
            venda.setPrecoUnitario(buscarProdutoPorId.getPrecoProduto());
            venda.setCliente(buscarClientePorId);
            venda.setProduto(buscarProdutoPorId);

            double total = buscarProdutoPorId.getPrecoProduto() * vendaDTO.getQuantidade();
            venda.setTotalVenda(total);

            int estoque = buscarProdutoPorId.getEstoqueProduto() - vendaDTO.getQuantidade();
            buscarProdutoPorId.setEstoqueProduto(estoque);

            return vendaRepository.save(venda);
        } else {
            throw new RuntimeException("Estoque insuficiente para produto: " + buscarProdutoPorId.getNomeProduto());
        }
    }

    public List<Venda> listarVendas() {
        return vendaRepository.findAll();
    }
}
