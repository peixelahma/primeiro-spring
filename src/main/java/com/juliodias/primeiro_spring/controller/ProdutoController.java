package com.juliodias.primeiro_spring.controller;

import com.juliodias.primeiro_spring.dto.ProdutoAtualizacaoRequest;
import com.juliodias.primeiro_spring.dto.ProdutoRequest;
import com.juliodias.primeiro_spring.dto.ProdutoResponse;
import com.juliodias.primeiro_spring.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProdutoController {
    
    private final ProdutoService produtoService;
    
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }
    
    @GetMapping("/produtos/{id}")
    public ProdutoResponse listaProdutosPorId(@PathVariable Long id) {
        return produtoService.findById(id);
    }
    
    @GetMapping("/produtos")
    public List<ProdutoResponse> listaProdutos() {
        return produtoService.list();
    }

    @PostMapping("/produtos")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoResponse cadastraProdutos(@Valid @RequestBody ProdutoRequest requestBody) {
        return produtoService.cadastro(requestBody);
    }

    @PutMapping("/produtos/{id}")
    public ProdutoResponse atualizarProduto(@PathVariable Long id,
                                            @Valid @RequestBody ProdutoRequest requestBody ) {
        return produtoService.atualizar(id,requestBody);
    }

    @DeleteMapping("/produtos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarProduto (@PathVariable Long id) {
        produtoService.excluir(id);
    }


    @PatchMapping("/produtos/{id}")
    public ProdutoResponse atualizarParcialProduto (@PathVariable Long id,
                                                    @RequestBody ProdutoAtualizacaoRequest request) {
        return produtoService.atualizarParcial(id, request);
    }
}
