package pg.edu.uce.avanzada.domain.repository;

import pg.edu.uce.avanzada.domain.model.Cliente;
import pg.edu.uce.avanzada.domain.model.Pasaporte;
import pg.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {

      public void create(Pedido pedido);
    public void delete(Integer id);
    public void update(Pedido pedido);
    public Pedido readById(Integer id);

}
