package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.Libro;
import pg.edu.uce.avanzada.domain.repository.LibroRepository;

@ApplicationScoped
@Transactional
public class LibroService {

    @Inject
    private LibroRepository libroRepository;

    public void create(Libro libro){
        this.libroRepository.create(libro);
    }

    public Libro readById(Integer id){
        return this.libroRepository.readById(id);
    }

    public void update(Libro libro){
        this.libroRepository.update(libro);
    }

    public void delete(Integer id){
        this.libroRepository.delete(id);
    }
}
