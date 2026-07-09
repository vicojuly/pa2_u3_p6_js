package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.AuditoriaService;
import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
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
        private EstudianteService estudianteService;

        @Inject
        private AuditoriaService auditoriaService;

        @Override
        public int run(String... args) throws Exception {
            
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Julia");
            estudiante.setApellido("Soto");
            estudiante.setCedula("0503976441");
            estudiante.setFechaNacimiento(LocalDate.of(2001, 5, 14));
            estudiante.setGenero("F");
            this.estudianteService.guardar(estudiante);

            estudiante.setNombre("Dayerlin");
            this.estudianteService.actualizar(2, estudiante);
            

            return 0;
            
       }
    }


}
 
 

