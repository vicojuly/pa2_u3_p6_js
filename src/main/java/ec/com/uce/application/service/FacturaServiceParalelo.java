package ec.com.uce.application.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.hibernate.Incubating;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl factrep;

    @Inject
    private MailService mailService;

    @Inject
    private ReporteService reporteService;

    @MedirTiempo
    public void guardar(Factura factura){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO FACTURA SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.factrep.persist(factura);

        //crear dos hilos
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        
        Reporte reporte = new Reporte();
        reporte.setNumero("093922939");
        reporte.setFecha(LocalDate.now());
        reporte.setRuc("030230202");
        reporte.setTipoReporte("accion");

        ReporteServiceTarea reporteTarea = new ReporteServiceTarea(reporte, reporteService);
        Future<?> reporteFuturo = executorService.submit(reporteTarea);

        Mail mail = new Mail();
        mail.setEmisor("juli@gmail.com");
        mail.setReceptor("kevin@gmail.com");
        mail.setFechaHora(LocalDateTime.now());
        mail.setMensaje("Hola mundo");

        MailServiceTarea mailServiceTarea = new MailServiceTarea(mail, mailService);
        Future<?> mailFuture = executorService.submit(mailServiceTarea);
        

        //indicar que no hay más tareas por enviar, cerrar el proceso de ejecución
    

        executorService.shutdown();
        
        try {
            Thread.sleep(129291);    
        } catch (Exception e) {
            
        }

    }

}
