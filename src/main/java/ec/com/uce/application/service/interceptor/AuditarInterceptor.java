package ec.com.uce.application.service.interceptor;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.application.service.AuditoriaService;
import ec.com.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
@Priority(2)
public class AuditarInterceptor {
    
    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke 
    public Object medir(InvocationContext context) throws Exception {

        Auditoria auditoria = new Auditoria();
        
        System.out.println("Iniciando Método: "+ context.getMethod().getName());
        String nombreMetodo =  context.getMethod().getName();

        Object argumentos[] = context.getParameters();
        String argumentosString = Arrays.toString(argumentos);

        System.out.println("Iniciando método:" +nombreMetodo + "| Argumentos: " + argumentosString);
        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();
        
        long fin = System.currentTimeMillis(); 
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: "+ tiempoTranscurrido + " ms |||||| "+ "Nombre método: "+ nombreMetodo + "\nArgumentos: " +argumentosString);

        // Validamos si excede los 255 caracteres y lo truncamos de forma segura
        if (argumentosString != null && argumentosString.length() > 255) {
            argumentosString = argumentosString.substring(0, 252) + "...";
        }

        auditoria.setArgumentos(argumentosString);
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setArgumentos(argumentosString);
        auditoria.setTiempoEjecucionms(tiempoTranscurrido);

        this.auditoriaService.guardar(auditoria);


        return resultado; 

    }
}

//cada vez que se guarde un estudiante, se dispara un interceptor llamado 
//archivo interceptor