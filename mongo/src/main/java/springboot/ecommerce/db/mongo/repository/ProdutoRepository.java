package springboot.ecommerce.db.mongo.repository;

import springboot.ecommerce.db.mongo.model.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProdutoRepository extends MongoRepository<Produto, String> {
}