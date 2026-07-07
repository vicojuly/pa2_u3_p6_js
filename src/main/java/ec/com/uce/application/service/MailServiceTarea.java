package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

//runnable interfaz que permite ejecutar una tarea en un hilo específico en el método RUN()
@Dependent
public class MailServiceTarea implements Runnable{

    @Inject
    private MailService mailService;

    private Mail mail;

    public void setMail(Mail mail){
        this.mail = mail;
    }

    public Mail getMail(){
        return mail;
    }

    @Override
    public void run() {
        System.out.println("Nombre del hilo MAILSERVICETAREA" +Thread.currentThread().getName());
        System.out.println(this.mailService);
        this.mailService.guardar(this.mail);


    }





}
