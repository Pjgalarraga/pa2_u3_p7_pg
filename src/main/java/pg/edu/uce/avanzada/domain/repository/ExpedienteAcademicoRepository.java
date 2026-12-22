package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.ExpedienteAcademico;

public interface ExpedienteAcademicoRepository {

    public void create(ExpedienteAcademico expedienteAcademico);

    public ExpedienteAcademico readById(Integer id);

    public void update(ExpedienteAcademico expedienteAcademico);

    public void delete(Integer id);

}
