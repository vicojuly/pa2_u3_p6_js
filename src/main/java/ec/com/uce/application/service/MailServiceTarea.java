package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.inject.Inject;

//runnable interfaz que permite ejecutar una tarea en un hilo específico en el método RUN()
public class MailServiceTarea implements Runnable{

    //@Inject
    private MailService mailService;

    private Mail mail;

    public MailServiceTarea(Mail mail, MailService mailService){
        this.mail = mail;
        this.mailService = mailService;
    }

    @Override
    public void run() {
        System.out.println(this.mailService);
        this.mailService.guardar(this.mail);


    }





}
