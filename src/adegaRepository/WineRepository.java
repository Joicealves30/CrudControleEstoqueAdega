package adegaRepository;

import adegaModel.Wine;
import java.util.ArrayList;
import java.util.List;

public class WineRepository {
    private List<Wine> vinhos = new ArrayList<>();
    private int contadorId = 1;

    public void cadastrar(Wine vinho) {
        vinho.setIdVinho(contadorId++);
        vinhos.add(vinho);
    }

    public List<Wine> listarTodos() {
        return new ArrayList<>(vinhos); 
    }

    public Wine buscarPorId(int idVinho) {
        for (Wine vinho : vinhos) {
            if (vinho.getIdVinho() == idVinho) {
                return vinho;
            }
        }
        return null;
    }

    public void atualizar(Wine vinho) {
        Wine existente = buscarPorId(vinho.getIdVinho());
        if (existente != null) {
            existente.setNome(vinho.getNome());
            existente.setSafra(vinho.getSafra());
            existente.setPrecoGarrafa(vinho.getPrecoGarrafa());
            existente.setEstoqueGarrafas(vinho.getEstoqueGarrafas());
        }
    }

    public void excluir(int idVinho) {
        vinhos.removeIf(vinho -> vinho.getIdVinho() == idVinho);
    }
}