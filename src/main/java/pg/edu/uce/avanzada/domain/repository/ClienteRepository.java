package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.Cliente;
import pg.edu.uce.avanzada.domain.model.Pasaporte;

public interface ClienteRepository {
    
    public void create(Cliente cliente);
    public void delete(Integer id);
    public void update(Cliente cliente);
    public Cliente readById(Integer id);

}
