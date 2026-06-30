package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl repoImpl;

    @MedirTiempo
    public void guardar(Reporte reporte){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO REPORTE SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.repoImpl.persist(reporte);
    }

    public Reporte buscarPorId(Integer id){ 
       return this.repoImpl.findById(id);
    }
}
