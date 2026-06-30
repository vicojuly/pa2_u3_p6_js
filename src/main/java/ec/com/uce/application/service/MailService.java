package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.infraestructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mailRep;

    @MedirTiempo
    public void guardar(Mail mail){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO MAIL SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.mailRep.persist(mail);
    }

    public Mail buscarPorId(Integer id){ 
        return this.mailRep.findById(id);
    }
    
}
