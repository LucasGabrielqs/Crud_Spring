package br.ifrn.edu.lucas.Exercicio_Spring.controller;
import br.ifrn.edu.lucas.Exercicio_Spring.models.ProdutosModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;



import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    private ArrayList<ProdutosModel> lista = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<List<ProdutosModel>> getProdutos() {
        return ResponseEntity.status(HttpStatus.OK).body(lista);
    }

    @PostMapping("/post")
    public ResponseEntity<String> postProduto(@RequestBody ProdutosModel produtosModel) {
        lista.add(produtosModel);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Produto foi criado com sucesso: " + produtosModel.getDescricao());
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<String> buscarProduto(@PathVariable long id) {
        for  (ProdutosModel produto : lista) {
            if (produto.getId() == id) {
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body("Produto Encontrado: " + produto.getDescricao());
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nenhum produto encontrado com o ID: " + id);
    }


    @PutMapping("/atualizar/{id}")
    public ResponseEntity<String> atualizarProduto(@PathVariable long id, @RequestBody ProdutosModel produtosModel) {
        for (ProdutosModel produto : lista) {
            if (produto.getId() == id){
                produto.setDescricao(produtosModel.getDescricao());
                produto.setQuantidade(produtosModel.getQuantidade());
                produto.setPreco(produtosModel.getPreco());
                return ResponseEntity.status(HttpStatus.OK).body("Produto com id " + produto.getId() + " atualizado com sucesso!");
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nenhum produto com o ID: " + id + " encontrado!");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduto(@PathVariable long id) {
        ProdutosModel produto_remover = null;
        for (ProdutosModel produto : lista) {
            if (produto.getId() == id) {
                produto_remover = produto;
            }
        }
        if  (produto_remover != null) {
            lista.remove(produto_remover);
            return ResponseEntity.status(HttpStatus.OK).body("Produto com id " + id + "removido com sucesso!");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nenhum produto com o ID: " + id + " encontrado!");
    }

}
