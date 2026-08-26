package gestao.api.infra.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import gestao.api.core.domain.entity.Vaga;

public interface VagaRepository extends JpaRepository<Vaga, UUID>{
  
}
