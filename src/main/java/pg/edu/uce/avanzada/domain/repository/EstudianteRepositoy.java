package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.Estudiante;

public interface EstudianteRepositoy {

    public void create(Estudiante estudiante);

    public Estudiante readById(Integer id);

    public void update(Estudiante estudiante);

    public void delete(Integer id);

}
