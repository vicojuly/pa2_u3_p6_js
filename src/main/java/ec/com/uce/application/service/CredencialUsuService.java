package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptor.Auditar;
import ec.com.uce.domain.model.CredencialUsuario;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.CredencialUsuRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CredencialUsuService {

    @Inject
    private CredencialUsuRepositoryImpl credencialRepository;

    public List<CredencialUsuario> buscarPorTipoMembresia(String tipoMembresia) {
        return credencialRepository.buscarPorTipoMembresia(tipoMembresia);
    }

    @Transactional
    public void registrarUsuario(CredencialUsuario credencialUsuario) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del HILO USUARIO SERVICE: "+nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        credencialRepository.persist(credencialUsuario);
    }

    public CredencialUsuario obtenerUsuario(Integer id) {
        return credencialRepository.findById(id);
    }

    @Auditar
    public void guardarListaUsuarios(List<CredencialUsuario> lista){
        for (CredencialUsuario credencial: lista) {
            this.registrarUsuario(credencial);
        }
    }

    @Auditar
    public void guardarListaUsuariosParalelo(List<CredencialUsuario> lista) {

        //El "reporte" solo es un nombrem que representa cada item de la lista, como en el for each
        lista.parallelStream().forEach(reporte -> {
            //Aqui se programa toda la logica que se quiere aplicar a cada item de la lista

            this.registrarUsuario(reporte);
            //DEMORA MUUUUUUUUUUUUCHO MENOS XD

        } );

    }


    public List<CredencialUsuario> listarTodos() {
        return credencialRepository.listAll();
    }

}
