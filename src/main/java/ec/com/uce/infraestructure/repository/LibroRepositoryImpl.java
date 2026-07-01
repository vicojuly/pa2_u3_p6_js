package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Libro;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LibroRepositoryImpl implements PanacheRepositoryBase<Libro, Integer>{

    public Libro buscarPorISBN(String ISBN) {
        return find("autor", ISBN).firstResult();
    }

}
