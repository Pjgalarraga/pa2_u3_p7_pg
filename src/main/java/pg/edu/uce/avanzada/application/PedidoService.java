package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.Pedido;
import pg.edu.uce.avanzada.domain.repository.PedidoRepository;

@Transactional
@ApplicationScoped
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public void create(Pedido pedido) {
        this.pedidoRepository.create(pedido);
    }

    public void delete(Integer id) {
        this.pedidoRepository.delete(id);
    }

    public void update(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    public Pedido readById(Integer id) {
        return this.pedidoRepository.readById(id);
    }
}
