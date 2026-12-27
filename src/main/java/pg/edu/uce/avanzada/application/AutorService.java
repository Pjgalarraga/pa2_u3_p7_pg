package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.Autor;
import pg.edu.uce.avanzada.domain.repository.AutorRepository;

@ApplicationScoped
@Transactional
public class AutorService {

    @Inject
    private AutorRepository autorRepository;

    public void create(Autor autor) {
        this.autorRepository.create(autor);
    }

    public Autor readById(Integer id) {
        return this.autorRepository.readById(id);
    }

    public void update(Autor autor) {
        this.autorRepository.update(autor);
    }

    public void delete(Integer id) {
        this.autorRepository.delete(id);
    }

}
