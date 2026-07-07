package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ReporteServiceTarea implements Runnable{

    @Inject
    private ReporteService reporteService;

    public Reporte reporte;

    public void setReporte(Reporte reporte){
        this.reporte = reporte;
    }

    public Reporte getReporte(){
        return reporte;
    }

    @Override
    public void run(){
        System.out.println("Nombre del hilo REPORTESERVICETAREA" +Thread.currentThread().getName());
        System.out.println(this.reporteService);
        this.reporteService.guardar(this.reporte);
    }
    
    
}
