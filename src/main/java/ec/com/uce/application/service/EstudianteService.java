package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptor.Archivo;
import ec.com.uce.application.service.interceptor.Auditar;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepositoryImpl;

    @Auditar
    @Archivo
    public void guardar(Estudiante estudiante){
        this.estudianteRepositoryImpl.persist(estudiante);
    }

    @Auditar
    public void actualizar(Integer id, Estudiante estudiante){
       Estudiante estudiant = this.estudianteRepositoryImpl.findById(id);
       if(estudiant != null){
        estudiant.setNombre(estudiante.getNombre());
        estudiant.setApellido(estudiante.getApellido());
        estudiant.setCedula(estudiante.getCedula());
        estudiant.setFechaNacimiento(estudiante.getFechaNacimiento());
        estudiant.setGenero(estudiante.getGenero());
       }

       
        this.estudianteRepositoryImpl.persist(estudiant);
        
    }

    @Auditar
    public void eliminar(Integer id){
        Estudiante e1 = this.estudianteRepositoryImpl.findById(id);

        if(e1 != null){
            this.estudianteRepositoryImpl.delete(e1);
        }
    }



}
