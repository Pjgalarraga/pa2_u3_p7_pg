package pg.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.List;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pg.edu.uce.avanzada.application.ClienteService;
import pg.edu.uce.avanzada.application.PasaporteService;
import pg.edu.uce.avanzada.application.PedidoService;
import pg.edu.uce.avanzada.application.PersonaService;
import pg.edu.uce.avanzada.domain.model.Cliente;
import pg.edu.uce.avanzada.domain.model.Pasaporte;
import pg.edu.uce.avanzada.domain.model.Pedido;
import pg.edu.uce.avanzada.domain.model.Persona;

@QuarkusMain
public class Main implements QuarkusApplication {


    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

    public static void main(String[] args) {
        io.quarkus.runtime.Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Iniciando Quarkus...");

       Cliente cliente = new Cliente();
        cliente.setNombre("Pedro");
        cliente.setCedula("1728840362");

       
         clienteService.create(cliente);

        
        for (String numero : List.of("PEDI-01", "PEDI-02", "PEDI-03")) {
            Pedido pedido = new Pedido();
            pedido.setNumero(numero);
            pedido.setFecha(LocalDate.now());
            pedido.setCliente(cliente);
            pedidoService.create(pedido);
        }






        



        return 0;
    }

}
