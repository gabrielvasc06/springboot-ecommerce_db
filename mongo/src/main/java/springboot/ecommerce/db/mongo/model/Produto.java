package springboot.ecommerce.db.mongo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import java.util.Map;

@Data
@Document(collection = "produtos")
public class Produto {

    @Id
    private String id;
    private String nome;
    private String categoria;
    private Double preco;
    private Map<String, Object> especificacoes;

}
