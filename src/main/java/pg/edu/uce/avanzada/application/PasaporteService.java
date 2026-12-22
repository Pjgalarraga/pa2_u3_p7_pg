package pg.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.avanzada.domain.model.Pasaporte;
import pg.edu.uce.avanzada.domain.repository.PasaporteRepository;

@ApplicationScoped
@Transactional
public class PasaporteService {

    @Inject
    private PasaporteRepository pasaporteRepository;
        
    public void create(Pasaporte pasaporte){
        this.pasaporteRepository.create(pasaporte);
    }
    public void delete(Integer id){
        this.pasaporteRepository.delete(id);
    }
    public void update(Pasaporte pasaporte){
        this.pasaporteRepository.update(pasaporte);
    }
    public Pasaporte readById(Integer id){
        return this.pasaporteRepository.readById(id);
    }

    


}
