package adegaFactory;

import adegaService.WineService;

public class ServiceFactory {

    public static WineService criarWineService() {
        return new WineService();
    }
    
    
}