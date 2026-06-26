package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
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
        private FacturaService factService;

        @Inject
        private MailService mailService;

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {
            
            Factura factura = new Factura();
            factura.setNumero("0002");
            factura.setRuc("0503976441001");
            factura.setFecha(LocalDate.now());
            this.factService.guardar(factura);

            Factura f = factService.buscarPorId(1);
            System.out.println(f.getNumero());
         
            Mail mail = new Mail();
            mail.setEmisor("julia@uce.edu.ec");
            mail.setReceptor("dayer@uce.edu.ec");
            mail.setFechaHora(LocalDateTime.now());
            mail.setNombrePropietario("Julia Soto");
            this.mailService.guardar(mail);

            Mail m = mailService.buscarPorId(1);
            System.out.println(m.getNombrePropietario());

            Reporte reporte = new Reporte();
            reporte.setFecha(LocalDate.now());
            reporte.setNumero("00001");
            reporte.setRuc("0503976441001");
            reporte.setTipoReporte("Alerta");
            this.reporteService.guardar(reporte);
            
            Reporte r = reporteService.buscarPorId(1);
            System.out.println(r.getRuc());




            return 0;
            
       }
    }


}
 
 

