package gestao.api.infra.configuration.seeders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import gestao.api.core.domain.entity.Vaga;
import gestao.api.infra.repository.VagaRepository;

@Component
public class VagaSeeders implements CommandLineRunner {

  @Autowired
  private VagaRepository vagaRepository;

  @Override
  public void run(String... args) throws Exception {
    if (vagaRepository.count() == 0) {
      for(int i = 0; i <= 2; i++){
        Vaga vaga = new Vaga();
        vaga.setStatus("LIVRE");
        vagaRepository.save(vaga);
      }
    }
  }  
}
