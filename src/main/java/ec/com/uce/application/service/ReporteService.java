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

@Transactional
@ApplicationScoped
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl repoImpl;

 
    public void guardar(Reporte reporte){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO REPORTE SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.repoImpl.persist(reporte);
    }

    public Reporte buscarPorId(Integer id){ 
       return this.repoImpl.findById(id);
    }

    @Auditar
    public void guardarListaReportesParalelo(List<Reporte> lista) {

        //El "reporte" solo es un nombrem que representa cada item de la lista, como en el for each
        lista.parallelStream().forEach(reporte -> {
            //Aqui se programa toda la logica que se quiere aplicar a cada item de la lista

            this.guardar(reporte);

            //DEMORA MUUUUUUUUUUUUCHO MENOS XD

        } );

    }


        @Auditar
    public void guardarListaReportes(List<Reporte> lista) {

        //El "reporte" solo es un nombrem que representa cada item de la lista, como en el for each
       for (Reporte reporte : lista) {
        this.guardar(reporte);
       }

    }
}
