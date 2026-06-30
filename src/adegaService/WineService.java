package adegaService;

import adegaModel.Wine;
import adegaRepository.WineRepository;
import java.util.List;

public class WineService {
    private WineRepository wineRepository = new WineRepository();

    public String salvar(Wine vinho) {
        if (vinho.getNome() == null || vinho.getNome().trim().isEmpty()) {
            return "O nome do vinho é obrigatório.";
        }
        if (vinho.getSafra() == null || vinho.getSafra().trim().isEmpty()) {
            return "A safra do vinho é obrigatória.";
        }
        if (vinho.getPrecoGarrafa() <= 0) {
            return "O preço da garrafa deve ser maior que zero.";
        }
        if (vinho.getEstoqueGarrafas() < 0) {
            return "O estoque de garrafas não pode ser negativo.";
        }

        if (vinho.getIdVinho() == 0) {
            wineRepository.cadastrar(vinho);
            return "Vinho cadastrado com sucesso!";
        } else {
            wineRepository.atualizar(vinho);
            return "Vinho atualizado com sucesso!";
        }
    }

    public List<Wine> listarVinhos() {
        return wineRepository.listarTodos();
    }

    public Wine buscarVinhoPorId(int id) {
        if (id <= 0) return null;
        return wineRepository.buscarPorId(id);
    }

    public String excluirVinho(int id) {
        if (id <= 0) return "ID inválido para exclusão.";
        Wine vinho = wineRepository.buscarPorId(id);
        if (vinho == null) return "Vinho não encontrado para exclusão.";
        
        wineRepository.excluir(id);
        return "Vinho excluído com sucesso!";
    }
}