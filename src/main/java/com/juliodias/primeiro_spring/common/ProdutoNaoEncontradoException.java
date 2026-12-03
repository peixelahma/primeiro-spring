package com.juliodias.primeiro_spring.common;

public class ProdutoNaoEncontradoException extends RuntimeException{

    public ProdutoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

