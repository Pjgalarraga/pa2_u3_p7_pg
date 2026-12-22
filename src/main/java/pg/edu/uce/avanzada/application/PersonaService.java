package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.Persona;
import pg.edu.uce.avanzada.domain.repository.PersonaRepository;

@Transactional
@ApplicationScoped
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository; 

    
    public void create(Persona persona){
        this.personaRepository.create(persona);
    }
    public void delete(Integer id){
        this.personaRepository.delete(id);
    }
    public void update(Persona persona){
        this.personaRepository.update(persona);
    }
    public Persona readById(Integer id){
        return this.personaRepository.readById(id);
    }



}
