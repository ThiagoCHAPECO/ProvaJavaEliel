package com.prova.eliel.services;

import com.prova.eliel.models.ProdutoModel;
import com.prova.eliel.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<ProdutoModel> ListarTodosProdutos(){
        return produtoRepository.findAll();
    }

    public Optional<ProdutoModel> buscarPorId(Long id){
        return produtoRepository.findById(id);
    }

    public void deletarProduto(Long id)throws ChangeSetPersister.NotFoundException {
        Optional<ProdutoModel> entity = produtoRepository.findById(id);
        if(entity.isPresent()){
            produtoRepository.deleteById(id);
        }else {
            throw new ChangeSetPersister.NotFoundException();
        }

    }

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public ProdutoModel atualizarProduto(Long id, ProdutoModel produtoModel){

        ProdutoModel produto = produtoRepository.findById(id).get();

        produto.setNome(produtoModel.getNome());
        produto.setDescricao(produtoModel.getDescricao());
        produto.setPreco(produtoModel.getPreco());
        produto.setProdutoEnum(produtoModel.getProdutoEnum());

        return produtoRepository.save(produto);
    }
}
