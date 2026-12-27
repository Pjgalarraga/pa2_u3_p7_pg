package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.Autor;
import pg.edu.uce.avanzada.domain.repository.AutorRepository;

@ApplicationScoped
public class AutorRepositoryImpl implements AutorRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Autor autor) {
        this.entityManager.persist(autor);

    }

    @Override
    public Autor readById(Integer id) {
        Autor autor = this.entityManager.find(Autor.class, id);

        return autor;
    }

    @Override
    public void update(Autor autor) {
        this.entityManager.merge(autor);
    }

    @Override
    public void delete(Integer id) {
        Optional<Autor> autor = Optional.ofNullable(this.readById(id));

        autor.ifPresent(this.entityManager::remove);

    }

}
