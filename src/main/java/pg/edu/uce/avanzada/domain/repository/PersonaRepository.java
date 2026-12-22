package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.Persona;

public interface PersonaRepository {

    public void create(Persona persona);
    public void delete(Integer id);
    public void update(Persona persona);
    public Persona readById(Integer id);



}
