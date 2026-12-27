package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.Libro;

public interface LibroRepository {

    public void create(Libro libro);

    public Libro readById(Integer id);

    public void update(Libro libro);

    public void delete(Integer id);
}
