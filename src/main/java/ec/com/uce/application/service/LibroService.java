package ec.com.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.CredencialUsuario;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.InventarioMobiliario;
import ec.com.uce.domain.model.Libro;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.LibroRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class LibroService {

    @Inject
    private LibroRepositoryImpl librRepoImpl;

    @Inject
    private CredencialUsuService credencialUsuService;

    @Inject
    private InventarioMobService inventarioMobService;

    public Libro obtenerLibroPorISBN(String ISBN) {
        return librRepoImpl.buscarPorISBN(ISBN);

    }

    public Libro obtenerLibro(Integer id) {
        return librRepoImpl.findById(id);
    }

    public List<Libro> listarTodos() {
        return librRepoImpl.listAll();
    }

    @MedirTiempo
    public void guardar(Libro libro){

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO LIBRO SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        this.librRepoImpl.persist(libro);
        
        CredencialUsuario usuario = new CredencialUsuario();
        usuario.setTipoMembresia("ESTUDIANTE");
        usuario.setFechaInicioMembresia(LocalDate.of(2026, 7, 1));
        usuario.setFechaFinMembresia(LocalDate.of(2026, 7, 15));
        usuario.setUsuario("Julia");
        this.credencialUsuService.registrarUsuario(usuario);

        InventarioMobiliario activo = new InventarioMobiliario();
        activo.setNombreActivo("Computadora Escritorio");
        activo.setValorCompra(new BigDecimal(1200));
        activo.setFechaAdquisicion(LocalDate.of(2026, 7, 2));
        activo.setCategoria("TECNOLOGIA");
        this.inventarioMobService.registrarInventario(activo);

    }

}
