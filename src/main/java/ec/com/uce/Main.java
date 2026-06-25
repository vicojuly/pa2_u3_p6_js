package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.domain.model.Factura;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
 
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }
 
    public static class App implements QuarkusApplication {

        @Inject
        private FacturaService factService;

        @Override
        public int run(String... args) throws Exception {
            
            // Factura factura = new Factura();
            // factura.setNumero("0002");
            // factura.setRuc("0503976441001");
            // factura.setFecha(LocalDate.now());
            // this.factService.guardar(factura);

             Factura f = factService.buscarPorId(1);
             System.out.println(f.getNumero());
            return 0;
            
       }
    }


}
 
 

