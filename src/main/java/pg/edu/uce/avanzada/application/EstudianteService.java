package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.Estudiante;
import pg.edu.uce.avanzada.domain.repository.EstudianteRepositoy;

@ApplicationScoped
@Transactional
public class EstudianteService {
    @Inject
    private EstudianteRepositoy estudianteRepositoy;

    public void create(Estudiante estudiante) {
        this.estudianteRepositoy.create(estudiante);

    }

    public Estudiante readById(Integer id) {
        return this.estudianteRepositoy.readById(id);
    }

    public void update(Estudiante estudiante) {
        this.estudianteRepositoy.update(estudiante);
    }

    public void delete(Integer id) {
        this.estudianteRepositoy.delete(id);
    }

}
