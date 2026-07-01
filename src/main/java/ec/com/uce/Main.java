package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.CredencialUsuService;
import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.InventarioMobService;
import ec.com.uce.application.service.LibroService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Libro;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.CredencialUsuRepositoryImpl;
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
        LibroService libroService;

        @Inject
        InventarioMobService inventarioMobService;

        @Inject
        CredencialUsuService credencialUsuService;

        @Override
        public int run(String... args) throws Exception {
            
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del HILO MAIN: "+nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            Libro libro = new Libro();
            libro.setAutor("J.K Rowling");
            libro.setISBN("23ASBA3323");
            libro.setTitulo("Harry Potter");
            this.libroService.guardar(libro);
        
            inventarioMobService.buscarPorCategoria("TECNOLOGIA");
            credencialUsuService.buscarPorTipoMembresia("ESTUDIANTE");


            return 0;
            
       }
    }


}
 
 

