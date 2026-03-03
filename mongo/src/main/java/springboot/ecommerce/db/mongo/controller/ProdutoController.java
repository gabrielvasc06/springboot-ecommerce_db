package springboot.ecommerce.db.mongo.controller;

import springboot.ecommerce.db.mongo.model.Produto;
import springboot.ecommerce.db.mongo.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoRepository repo;

    @PostMapping
    public Produto salvar(@RequestBody Produto p) {
        return repo.save(p);
    }

    @GetMapping
    public List<Produto> listar() {
        return repo.findAll();
    }


}