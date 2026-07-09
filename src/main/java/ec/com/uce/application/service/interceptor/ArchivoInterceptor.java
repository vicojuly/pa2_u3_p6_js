package ec.com.uce.application.service.interceptor;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Archivo
@Interceptor
@Priority(2)
public class ArchivoInterceptor {

    @AroundInvoke
    public Object crearArchivo(InvocationContext context) throws Exception{

        System.out.println("Iniciando Método: "+ context.getMethod().getName());
        String nombreMetodo =  context.getMethod().getName();

        Object argumentos[] = context.getParameters();
        String argumentosString = Arrays.toString(argumentos);

        LocalDate fecha = LocalDate.now();

        try (FileWriter writer = new FileWriter("ejemplo.txt")) { 
            writer.write(nombreMetodo + " " + fecha + "\nArgs: " + argumentosString); 
        } catch (IOException e) { 
            System.out.println("Un error ocurrió"); e.printStackTrace(); 
        }

        Object resultado = context.proceed();
        return resultado;
    }

}
