package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptor.MedirTiempo;
import ec.com.uce.domain.model.CredencialUsuario;
import ec.com.uce.domain.model.Libro;
import ec.com.uce.infraestructure.repository.CredencialUsuRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CredencialUsuService {

    @Inject
    private CredencialUsuRepositoryImpl credencialRepository;

    @MedirTiempo
    public List<CredencialUsuario> buscarPorTipoMembresia(String tipoMembresia) {
        return credencialRepository.buscarPorTipoMembresia(tipoMembresia);
    }

    @MedirTiempo
    public void registrarUsuario(CredencialUsuario credencialUsuario) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO USUARIO SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        credencialRepository.persist(credencialUsuario);
    }

    public CredencialUsuario obtenerUsuario(Integer id) {
        return credencialRepository.findById(id);
    }

    public List<CredencialUsuario> listarTodos() {
        return credencialRepository.listAll();
    }

}
