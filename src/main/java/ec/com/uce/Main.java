package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.CredencialUsuService;
import ec.com.uce.domain.model.CredencialUsuario;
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
        CredencialUsuService credencialUsuService;

        @Override
        public int run(String... args) throws Exception {
            
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del HILO MAIN: "+nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            List<CredencialUsuario> lista = new ArrayList<>();

            for (int i = 0; i <= 500000; i++) {
                CredencialUsuario cu1 = new CredencialUsuario();
                cu1.setUsuario("Julia Soto");
                cu1.setTipoMembresia("premium");
                cu1.setFechaFinMembresia(LocalDate.of(2026, 11, 6));
                cu1.setFechaInicioMembresia(LocalDate.of(2026, 5, 14));
                lista.add(cu1);
            }

            this.credencialUsuService.guardarListaUsuariosParalelo(lista);
            return 0;
            
       }
    }


}
 
 

