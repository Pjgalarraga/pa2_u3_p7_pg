package pg.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pg.edu.uce.avanzada.domain.model.Persona;
import pg.edu.uce.avanzada.domain.repository.PersonaRepository;

@ApplicationScoped
public class PersonaRepositoryImpl implements PersonaRepository {
    @Inject
    private EntityManager entityManager;



    @Override
    public void create(Persona persona) {
        this.entityManager.persist(persona); 
    }

    @Override
    public void delete(Integer id) {
       Optional<Persona> persona = Optional.of(this.readById(id));
       persona.ifPresent(entityManager::remove);
    
    }

    @Override
    public void update(Persona persona) {
        this.entityManager.merge(persona);
     }

    @Override
    public Persona readById(Integer id) {
       Persona persona = this.entityManager.find(Persona.class, id);
       return persona;
    
    
    }

}
