package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.InventarioMobiliario;
import ec.com.uce.infraestructure.repository.InventarioMobRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class InventarioMobService {

    @Inject
    private InventarioMobRepositoryImpl inventRepository;

    @MedirTiempo
    public List<InventarioMobiliario> buscarPorCategoria(String categoria) {
        return inventRepository.buscarPorCategoria(categoria);
    }

    @MedirTiempo
    public void registrarInventario(InventarioMobiliario mobiliario) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO INVENTARIO SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        inventRepository.persist(mobiliario);
    }

    public InventarioMobiliario obtenerInventario(Integer id) {
        return inventRepository.findById(id);
    }

    public List<InventarioMobiliario> listarTodos() {
        return inventRepository.listAll();
    }

}
