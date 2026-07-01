package ec.com.uce.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.CriteriaBuilder.In;

@Table(name = "inventario_mobiliario")
@Entity
public class InventarioMobiliario {

    @Id
    @SequenceGenerator(name = "sec_inventario_mobiliario_generador", sequenceName = "sec_inventario_mobiliario", allocationSize = 1) 
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sec_inventario_mobiliario_generador")
    @Column(name = "usua_id")
    private Integer id;

   @Column(name = "inve_nombre_activo")
    private String nombreActivo;

    @Column(name = "inve_categoria")
    private String categoria;

    @Column(name = "inve_fecha_adquisicion")
    private LocalDate fechaAdquisicion;

    @Column(name = "inve_valor_compra")
    private BigDecimal valorCompra;

    public String getNombreActivo() {
        return nombreActivo;
    }

    public void setNombreActivo(String nombreActivo) {
        this.nombreActivo = nombreActivo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public BigDecimal getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(BigDecimal valorCompra) {
        this.valorCompra = valorCompra;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    

}
