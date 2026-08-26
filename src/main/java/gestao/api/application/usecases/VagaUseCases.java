package gestao.api.application.usecases;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestao.api.Presentation.http.dto.EntradaDto;
import gestao.api.core.domain.entity.Ticket;
import gestao.api.core.domain.entity.Vaga;
import gestao.api.infra.repository.TicketRepository;
import gestao.api.infra.repository.VagaRepository;

@Service
public class VagaUseCases {

  @Autowired
  private VagaRepository vagaRepository;

  @Autowired
  TicketRepository ticketRepository;

  public List<Vaga> CheckAvailable(){
    var allSpots = this.vagaRepository.findAll();
    List<Vaga> allAvailableSpots = allSpots.stream()
      .filter(vaga -> "livre".toUpperCase().equals(vaga.getStatus()))
      .collect(Collectors.toList());

    return allAvailableSpots;
  }

  public Optional<Ticket> ChechIn(EntradaDto entrada){
    List<Vaga> allSpots = this.vagaRepository.findAll();

    List<Vaga> allAvailableSpots = allSpots.stream()
      .filter(vaga -> "Livre".toUpperCase().equals(vaga.getStatus()))
      .collect(Collectors.toList());

    if (allAvailableSpots.isEmpty()) {
      return Optional.empty();
    }

    allAvailableSpots.get(0).setStatus("Ocupado".toUpperCase());
    Ticket ticket = new Ticket();
      
    ticket.setPlaca(entrada.getPlaca());
    ticket.setDataDeEntrada(entrada.getDataDeEntrada());
    ticket.setHoraDeEntrada(entrada.getHoraDeEntrada());
    //ticket.setVagaID(allAvailableSpots.get(0).getId());

    return Optional.of(ticketRepository.save(ticket));
  }
}
