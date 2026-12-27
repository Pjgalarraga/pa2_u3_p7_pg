package pg.edu.uce.avanzada;



import java.time.LocalDate;
import java.util.List;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pg.edu.uce.avanzada.application.AutorService;
import pg.edu.uce.avanzada.application.LibroService;
import pg.edu.uce.avanzada.domain.model.Autor;
import pg.edu.uce.avanzada.domain.model.Libro;



@QuarkusMain
public class Main implements QuarkusApplication {

@Inject
LibroService libroService;

@Inject
AutorService autorService;

    public static void main(String[] args) {
        io.quarkus.runtime.Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Iniciando Quarkus...");

        Autor autor = new Autor();
        autor.setNombre("Gabriel Garcia Marquez");
        autor.setNacionalidad("Colombiana");

        autorService.create(autor);

        List<String> titulos = List.of(
            "Cien anios de soledad",
            "El amor en los tiempos del colera",
            "Cronica de una muerte anunciada"
        );

        for(String titulo: titulos){
            
            Libro libro = new Libro();
            libro.setTitulo(titulo);
            libro.setFechaPublicacion(LocalDate.now());
            libro.setAutor(autor);
            libroService.create(libro);
        }
       




        return 0;
    }

}
