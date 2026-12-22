package pg.edu.uce.avanzada;



import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pg.edu.uce.avanzada.application.EstudianteService;
import pg.edu.uce.avanzada.application.ExpedienteAcademicoService;
import pg.edu.uce.avanzada.domain.model.Estudiante;
import pg.edu.uce.avanzada.domain.model.ExpedienteAcademico;


@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    EstudianteService estudianteService;

    @Inject
    ExpedienteAcademicoService expedienteAcademicoService;

    public static void main(String[] args) {
        io.quarkus.runtime.Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Iniciando Quarkus...");

        //Guardamos solo un estudiante
        Estudiante e1 = new Estudiante();
        e1.setNombre("Pedro");
        e1.setCedula("1728840362");

       // this.estudianteService.create(e1);


        //Guardamos un expediente con un estudiante 
        Estudiante e2 = new Estudiante();
        e2.setNombre("Juan");
        e2.setCedula("1785429831");


        ExpedienteAcademico expedienteAcademico = new ExpedienteAcademico();
        expedienteAcademico.setCodigoMatricula("EXP-001");
        expedienteAcademico.setPromedio(16.50);
        expedienteAcademico.setEstudiante(e2);

       // this.expedienteAcademicoService.create(expedienteAcademico);


       Estudiante estudiante = this.estudianteService.readById(1);
       System.out.println("Estudiante encontrado: " + estudiante);

       ExpedienteAcademico expedienteAcademico2 = this.expedienteAcademicoService.readById(1);
       System.out.println("Expediente encontrado: " + expedienteAcademico2);



        return 0;
    }

}
