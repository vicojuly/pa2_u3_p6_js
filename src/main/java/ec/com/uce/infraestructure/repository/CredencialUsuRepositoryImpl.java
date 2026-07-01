package ec.com.uce.infraestructure.repository;

import java.util.List;

import ec.com.uce.domain.model.CredencialUsuario;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CredencialUsuRepositoryImpl implements PanacheRepositoryBase<CredencialUsuario, Integer>{

    public List<CredencialUsuario> buscarPorTipoMembresia(String tipoMembresia) {
        return find("tipoMembresia", tipoMembresia).list();
    }
}
