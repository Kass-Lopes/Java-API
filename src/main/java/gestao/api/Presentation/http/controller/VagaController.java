package gestao.api.Presentation.http.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestao.api.Presentation.http.dto.EntradaDto;
import gestao.api.Presentation.http.mappers.ResponseTicketMapper;
import gestao.api.application.usecases.VagaUseCases;
import gestao.api.core.domain.entity.Ticket;
import gestao.api.core.domain.entity.Vaga;

@RequestMapping("/api/parking")
@RestController
public class VagaController {

  @Autowired
  private VagaUseCases vagaUseCases;

  @Autowired
  private ResponseTicketMapper responseTicketMapper;
  
  @PostMapping("/check-in")
  public ResponseEntity<?> ChechIn(@RequestBody EntradaDto entrada){

    Optional <Ticket> optionalTicket = vagaUseCases.ChechIn(entrada);

    if (optionalTicket.isPresent()) {
      Ticket ticket = optionalTicket.get();
      return ResponseEntity.status(201)
      .body(responseTicketMapper.execute(ticket));
    }
    return ResponseEntity.status(404).body("Todas as vagas já foram ocupadas.");
  }

  @GetMapping("/spots/available")
  public List<Vaga> CheckAvailable(){
    return vagaUseCases.CheckAvailable();
  }
}
