package ec.com.uce.application.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepositoryImpl factrep;

    @Inject
    private ReporteService repServ;

    @Inject
    private MailService mailServ;

    @MedirTiempo
    public void guardar(Factura factura){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO FACTURA SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.factrep.persist(factura);
        
        Reporte reporte = new Reporte();
        reporte.setNumero("093922939");
        reporte.setFecha(LocalDate.now());
        reporte.setRuc("030230202");
        reporte.setTipoReporte("accion");
        this.repServ.guardar(reporte);

        Mail mail = new Mail();
        mail.setEmisor("juli@gmail.com");
        mail.setReceptor("kevin@gmail.com");
        mail.setFechaHora(LocalDateTime.now());
        mail.setMensaje("Hola mundo");
        this.mailServ.guardar(mail);



    }

    public Factura buscarPorId(Integer id){ 
        return this.factrep.findById(id);
    }



}
