package pg.edu.uce.avanzada;

import java.time.LocalDate;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pg.edu.uce.avanzada.application.PasaporteService;
import pg.edu.uce.avanzada.application.PersonaService;
import pg.edu.uce.avanzada.domain.model.Pasaporte;
import pg.edu.uce.avanzada.domain.model.Persona;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        io.quarkus.runtime.Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Iniciando Quarkus...");

      
        Pasaporte pasaporte = this.pasaporteService.readById(2);

       System.out.println(pasaporte.getNumero());
       System.out.println(pasaporte.getFechaEmision());

        return 0;
    }

}
