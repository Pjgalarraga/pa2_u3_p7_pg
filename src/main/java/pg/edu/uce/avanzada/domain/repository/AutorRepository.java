package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.Autor;

public interface AutorRepository {

    public void create(Autor autor);
    public Autor readById(Integer id);
    public void update(Autor autor);
    public void delete(Integer id);

    

}
