package br.fiap.com.EstudoExame2.controller;

import br.fiap.com.EstudoExame2.dto.ProdutoDTO;
import br.fiap.com.EstudoExame2.model.Produto;
import br.fiap.com.EstudoExame2.service.ProdutoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    @PostMapping
    public Produto criarProduto(@RequestBody ProdutoDTO proodutoDTO) {
        return produtoService.criarProduto(proodutoDTO);
    }

    @GetMapping("/{id}")
    public Produto buscarProdutosporId(@PathVariable String id) {
        return produtoService.buscarProdutosporId(id);
    }

    @GetMapping
    public List<Produto> buscarProdutos() {
        return produtoService.buscarProdutos();
    }
}
