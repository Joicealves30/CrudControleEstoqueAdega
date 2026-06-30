package adegaController;

import adegaModel.Wine;
import adegaService.WineService;
import adegaFactory.ServiceFactory;
import java.util.List;

public class WineControl {
    
    // A usar a Factory em vez de instanciar diretamente
    private WineService wineService = ServiceFactory.criarWineService();

    public String salvar(Wine vinho) {
        return wineService.salvar(vinho);
    }

    public List<Wine> listarVinhos() {
        return wineService.listarVinhos();
    }

    public Wine buscarVinhoPorId(int id) {
        return wineService.buscarVinhoPorId(id);
    }

    public String excluirVinho(int id) {
        return wineService.excluirVinho(id);
    }
}