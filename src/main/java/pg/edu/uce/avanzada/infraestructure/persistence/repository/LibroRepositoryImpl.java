package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.Libro;
import pg.edu.uce.avanzada.domain.repository.LibroRepository;

@ApplicationScoped
public class LibroRepositoryImpl implements LibroRepository {


    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Libro libro) {
      this.entityManager.persist(libro);
     }

    @Override
    public Libro readById(Integer id) {
      Libro libro = this.entityManager.find(Libro.class, id);
      return libro;
    
    
    }

    @Override
    public void update(Libro libro) {
      this.entityManager.merge(libro);
     }

    @Override
    public void delete(Integer id) {
      Optional<Libro> libro = Optional.ofNullable(this.readById(id));
    
      libro.ifPresent(this.entityManager::remove);
    }



}
