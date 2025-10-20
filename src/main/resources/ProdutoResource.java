import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/produtos")
public class ProdutoResource {

    private final ProdutoService produtoService;

    @Inject
    public ProdutoResource(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Produto> listarProdutos() {
        return produtoService.listarProdutos();
    }
}