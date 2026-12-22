package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.ExpedienteAcademico;
import pg.edu.uce.avanzada.domain.repository.ExpedienteAcademicoRepository;

@ApplicationScoped
public class ExpedienteAcademicoRepositoryImpl implements ExpedienteAcademicoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(ExpedienteAcademico expedienteAcademico) {
        this.entityManager.persist(expedienteAcademico);
    }

    @Override
    public ExpedienteAcademico readById(Integer id) {
        ExpedienteAcademico expedienteAcademico = this.entityManager.find(ExpedienteAcademico.class, id);
        return expedienteAcademico;

    }

    @Override
    public void update(ExpedienteAcademico expedienteAcademico) {
        this.entityManager.merge(expedienteAcademico);
    }

    @Override
    public void delete(Integer id) {
        Optional<ExpedienteAcademico> expedienteAcademico = Optional.of(this.readById(id));
        expedienteAcademico.ifPresent(this.entityManager::remove);
    }

}
