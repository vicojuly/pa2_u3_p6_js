package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.inject.Inject;

public class ReporteServiceTarea implements Runnable{

    private ReporteService reporteService;

    public Reporte reporte;

    public ReporteServiceTarea(Reporte reporte, ReporteService reporteService){
        this.reporte = reporte;
        this.reporteService = reporteService;
    }

    @Override
    public void run(){
        System.out.println(this.reporteService);
        this.reporteService.guardar(this.reporte);
    }
    
    
}
