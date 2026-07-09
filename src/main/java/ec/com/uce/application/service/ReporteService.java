package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptor.Auditar;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl repoImpl;

    @Auditar
    public void guardar(Reporte reporte){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO REPORTE SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        try{
            Thread.sleep(3000);
        } catch(InterruptedException e){
            e.printStackTrace();
        }
        this.repoImpl.persist(reporte);
    }

    @Auditar
    public void guardarListaReportes(List<Reporte> lista){
        for (Reporte reporte : lista) {
            this.guardar(reporte);
        }
    }


    public Reporte buscarPorId(Integer id){ 
       return this.repoImpl.findById(id);
    }
}
