package ec.com.uce.infraestructure.repository;

import java.util.List;

import ec.com.uce.domain.model.InventarioMobiliario;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventarioMobRepositoryImpl implements PanacheRepositoryBase<InventarioMobiliario, Integer> {

    public List<InventarioMobiliario> buscarPorCategoria(String categoria) {
        return find("categoria", categoria).list();
    }

}
