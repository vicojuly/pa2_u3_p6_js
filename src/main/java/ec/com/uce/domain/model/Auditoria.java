package ec.com.uce.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditoria")
public class Auditoria extends PanacheEntityBase{

    @Id
    @SequenceGenerator(name = "sec_auditoria_generador", sequenceName = "sec_auditoria", allocationSize = 1) 
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sec_auditoria_generador")
    @Column(name = "audi_id")
    private Integer id;

    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;

    @Column(name = "audi_argumentos")
    private String argumentos;

    @Column(name = "audi_fecha_hora_ejecucion")
    private LocalDateTime fechaHoraEjecucion;

    @Column(name = "audi_tiempo_ejecucion_ms")
    private Long tiempoEjecucionms;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public String getArgumentos() {
        return argumentos;
    }

    public void setArgumentos(String argumentos) {
        this.argumentos = argumentos;
    }

    public LocalDateTime getFechaHoraEjecucion() {
        return fechaHoraEjecucion;
    }

    public void setFechaHoraEjecucion(LocalDateTime fechaHoraEjecucion) {
        this.fechaHoraEjecucion = fechaHoraEjecucion;
    }

    public Long getTiempoEjecucionms() {
        return tiempoEjecucionms;
    }

    public void setTiempoEjecucionms(Long tiempoEjecucionms) {
        this.tiempoEjecucionms = tiempoEjecucionms;
    }

    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", argumentos=" + argumentos
                + ", fechaHoraEjecucion=" + fechaHoraEjecucion + ", tiempoEjecucionms=" + tiempoEjecucionms + "]";
    }

    
    


}
