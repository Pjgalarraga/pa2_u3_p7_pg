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

        // insertar una persona sin pasaporte
        Persona p1 = new Persona();
        p1.setNombre("Pedro");
        p1.setCedula("1728840362");

        // this.personaService.create(p1);

        // insertar una persona con pasaporte
        Persona p2 = new Persona();
        p2.setNombre("Luis");
        p2.setCedula("1728840343");

        Pasaporte pa2 = new Pasaporte();
        pa2.setFechaEmision(LocalDate.now());
        pa2.setNumero("PAS-001");
        pa2.setPersona(p2);

        // this.pasaporteService.create(pa2);

        Persona persona = this.personaService.readById(1);

        System.out.println("Persona encontrada: " + persona);

        Pasaporte pasaporte = this.pasaporteService.readById(2);

        System.out.println("Pasaporte encontrado: " + pasaporte);

        return 0;
    }

}
