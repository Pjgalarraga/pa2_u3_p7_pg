package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.Estudiante;
import pg.edu.uce.avanzada.domain.repository.EstudianteRepositoy;

@ApplicationScoped
public class EstudianteRepositoryImpl implements EstudianteRepositoy {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @Override
    public Estudiante readById(Integer id) {
        Estudiante estudiante = this.entityManager.find(Estudiante.class, id);

        return estudiante;
    }

    @Override
    public void update(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        Optional<Estudiante> estudiante = Optional.of(this.readById(id));

        estudiante.ifPresent(this.entityManager::remove);

    }

}
