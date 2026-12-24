package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.Cliente;
import pg.edu.uce.avanzada.domain.model.Pasaporte;
import pg.edu.uce.avanzada.domain.repository.ClienteRepository;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
      this.entityManager.persist(cliente);}

    @Override
    public void delete(Integer id) {
     Optional<Cliente> cliente = Optional.of(this.readById(id));
    cliente.ifPresent(this.entityManager::remove);
    }

    @Override
    public void update(Cliente cliente) {
      this.entityManager.merge(cliente); }

    @Override
    public Cliente readById(Integer id) {
       Cliente cliente = this.entityManager.find(Cliente.class, id);
    return cliente; }

}
