package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.Pedido;
import pg.edu.uce.avanzada.domain.repository.PedidoRepository;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;
    @Override
    public void create(Pedido pedido) {
    this.entityManager.persist(pedido);}

    @Override
    public void delete(Integer id) {
     Optional<Pedido> pedido = Optional.of(this.readById(id));
    pedido.ifPresent(this.entityManager::remove);}

    @Override
    public void update(Pedido pedido) {
      this.entityManager.merge(pedido);}

    @Override
    public Pedido readById(Integer id) {
      Pedido pedido = this.entityManager.find(Pedido.class, id);
    return pedido; }

}
