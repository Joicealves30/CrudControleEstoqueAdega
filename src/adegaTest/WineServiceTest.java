package adegaTest;

import adegaModel.Wine;
import adegaService.WineService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WineServiceTest {

    @Test
    public void testSalvarVinhoComSucesso() {
        // Preparação (Arrange)
        WineService service = new WineService();
        Wine vinho = new Wine(0, "Tinto Seco", "2021", 45.50, 100);

        // Ação (Act)
        String resultado = service.salvar(vinho);

        // Verificação (Assert)
        assertEquals("Vinho cadastrado com sucesso!", resultado);
    }

    @Test
    public void testNaoDeveSalvarVinhoSemNome() {
        WineService service = new WineService();
        // Vinho com nome vazio
        Wine vinho = new Wine(0, "", "2021", 45.50, 100);

        String resultado = service.salvar(vinho);

        assertEquals("O nome do vinho é obrigatório.", resultado);
    }
    
    @Test
    public void testNaoDeveSalvarVinhoComPrecoNegativo() {
        WineService service = new WineService();
        // Vinho com preço a 0
        Wine vinho = new Wine(0, "Vinho Verde", "2023", 0.0, 50);

        String resultado = service.salvar(vinho);

        assertEquals("O preço da garrafa deve ser maior que zero.", resultado);
    }
}