package ec.com.uce.domain.model;

import java.time.LocalDate;

import io.quarkus.runtime.annotations.IgnoreProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "credencial_usuario")
@Entity
public class CredencialUsuario {

    @Id
    @SequenceGenerator(name = "sec_credencial_usuario_generador", sequenceName = "sec_credencial_usuario", allocationSize = 1) 
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sec_credencial_usuario_generador")
    @Column(name = "usua_id")
    private Integer id;

    @Column(name = "usua_nombre")
    private String usuario;

    @Column(name = "usua_fecha_inicio_membresia")
    private LocalDate fechaInicioMembresia;

    @Column(name = "usua_fecha_fin_membresia")
    private LocalDate fechaFinMembresia;

    @Column(name = "usua_tipo_membresia")
    private String tipoMembresia;


    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public LocalDate getFechaInicioMembresia() {
        return fechaInicioMembresia;
    }

    public void setFechaInicioMembresia(LocalDate fechaInicioMembresia) {
        this.fechaInicioMembresia = fechaInicioMembresia;
    }

    public LocalDate getFechaFinMembresia() {
        return fechaFinMembresia;
    }

    public void setFechaFinMembresia(LocalDate fechaFinMembresia) {
        this.fechaFinMembresia = fechaFinMembresia;
    }

    public String getTipoMembresia() {
        return tipoMembresia;
    }

    public void setTipoMembresia(String tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }



}
