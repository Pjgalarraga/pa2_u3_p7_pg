package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.Pasaporte;

import pg.edu.uce.avanzada.domain.repository.PasaporteRepository;

@ApplicationScoped
public class PasaporteRepositoryImpl implements  PasaporteRepository{

    @Inject
    private EntityManager entityManager;


    @Override
    public void create(Pasaporte pasaporte) {
     this.entityManager.persist(pasaporte); 
    }

    @Override
    public void delete(Integer id) {
      Optional<Pasaporte> pasaporte = Optional.of(this.readById(id));
       pasaporte.ifPresent(entityManager::remove);
    
    }

    @Override
    public void update(Pasaporte pasaporte) {
       this.entityManager.merge(pasaporte);
     }

    @Override
    public Pasaporte readById(Integer id) {
         Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id);
       return pasaporte;
    
    }

}
