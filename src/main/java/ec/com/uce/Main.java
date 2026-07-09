package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
        private ReporteService ReporteService;

        @Override
        public int run(String... args) throws Exception {
            
            List<Reporte> lista = new ArrayList<>();
            Reporte reporte1 = new Reporte();
            reporte1.setFecha(LocalDate.now());
            reporte1.setNumero("00001");
            reporte1.setRuc("05039764410001");
            reporte1.setTipoReporte("prueba");

            Reporte reporte2 = new Reporte();
            reporte2.setFecha(LocalDate.now());
            reporte2.setNumero("00002");
            reporte2.setRuc("05039763230001");
            reporte2.setTipoReporte("Crit");

            Reporte reporte3 = new Reporte();
            reporte3.setFecha(LocalDate.now());
            reporte3.setNumero("00003");
            reporte3.setRuc("05039764230001");
            reporte3.setTipoReporte("Norma");

            Reporte reporte4 = new Reporte();
            reporte4.setFecha(LocalDate.now());
            reporte4.setNumero("00004");
            reporte4.setRuc("05039764210001");
            reporte4.setTipoReporte("Per");

            Reporte reporte5 = new Reporte();
            reporte5.setFecha(LocalDate.now());
            reporte5.setNumero("00005");
            reporte5.setRuc("05039763410001");
            reporte5.setTipoReporte("prueba");

            Reporte reporte6 = new Reporte();
            reporte6.setFecha(LocalDate.now());
            reporte6.setNumero("00006");
            reporte6.setRuc("050397642340001");
            reporte6.setTipoReporte("prueba");

            Reporte reporte7 = new Reporte();
            reporte7.setFecha(LocalDate.now());
            reporte7.setNumero("00007");
            reporte7.setRuc("05039762310001");
            reporte7.setTipoReporte("Crit");

            lista.add(reporte1);
            lista.add(reporte2);
            lista.add(reporte3);
            lista.add(reporte4);
            lista.add(reporte5);
            lista.add(reporte6);
            lista.add(reporte7);

            for (int i = 0; i < 5; i++) {
                Reporte r1 = new Reporte();
                r1.setFecha(LocalDate.now());
                r1.setNumero("000" + i);
                r1.setRuc("023002032" + i);
                r1.setTipoReporte("crit");
                lista.add(r1);
            }

            this.ReporteService.guardarListaReportes(lista);
            

            return 0;
            
       }
    }


}
 
 

