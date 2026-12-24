package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.Cliente;
import pg.edu.uce.avanzada.domain.repository.ClienteRepository;

@Transactional
@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

      public void create(Cliente cliente){
        this.clienteRepository.create(cliente);
      }
    public void delete(Integer id){
        this.clienteRepository.delete(id);
    }
    public void update(Cliente cliente){
        this.clienteRepository.update(cliente);
    }
    public Cliente readById(Integer id){
        return  this.clienteRepository.readById(id);
    }

}
