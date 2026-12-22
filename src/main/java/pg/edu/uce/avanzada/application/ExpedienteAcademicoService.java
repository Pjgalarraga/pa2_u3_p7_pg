package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.ExpedienteAcademico;
import pg.edu.uce.avanzada.domain.repository.ExpedienteAcademicoRepository;

@ApplicationScoped
@Transactional
public class ExpedienteAcademicoService {

    @Inject
    private ExpedienteAcademicoRepository expedienteAcademicoRepository;

    public void create(ExpedienteAcademico expedienteAcademico){
        this.expedienteAcademicoRepository.create(expedienteAcademico);
    }

    public ExpedienteAcademico readById(Integer id){
        return this.expedienteAcademicoRepository.readById(id);
    }

    public void update(ExpedienteAcademico expedienteAcademico){
        this.expedienteAcademicoRepository.update(expedienteAcademico);
    }

    public void delete(Integer id){
        this.expedienteAcademicoRepository.delete(id);
    }

}
