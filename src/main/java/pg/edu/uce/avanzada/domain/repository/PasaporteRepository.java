package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.Pasaporte;


public interface PasaporteRepository {

    
    public void create(Pasaporte pasaporte);
    public void delete(Integer id);
    public void update(Pasaporte pasaporte);
    public Pasaporte readById(Integer id);

}
