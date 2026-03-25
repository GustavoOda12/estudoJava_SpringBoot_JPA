package br.fiap.com.EstudoExame2.service;

import br.fiap.com.EstudoExame2.dto.ProdutoDTO;
import br.fiap.com.EstudoExame2.model.Produto;
import br.fiap.com.EstudoExame2.repository.ProdutoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public Produto criarProduto(@RequestBody ProdutoDTO produtoDTO) {
        Produto produto = new Produto();
        produto.setNomeProduto(produtoDTO.getNomeProduto());
        produto.setPrecoProduto(produtoDTO.getPrecoProduto());
        produto.setEstoqueProduto(produtoDTO.getEstoqueProduto());
        return produtoRepository.save(produto);
    };

    public Produto buscarProdutosporId(String idProduto) {
        return produtoRepository.findById(idProduto).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<Produto> buscarProdutos() {
        return produtoRepository.findAll();
    }
}
