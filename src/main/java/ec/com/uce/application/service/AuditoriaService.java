package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.Archivo;
import ec.com.uce.application.service.interceptor.Auditar;
import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.infraestructure.repository.AuditoriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class AuditoriaService {

    @Inject
    private AuditoriaRepositoryImpl auditoriaRepositoryImpl;

    public void guardar(Auditoria auditoria){
        this.auditoriaRepositoryImpl.persist(auditoria);

        
    }

}
