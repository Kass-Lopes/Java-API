package gestao.api.Presentation.http.mappers;

import org.springframework.stereotype.Service;

import gestao.api.Presentation.http.dto.ResponseTicketDto;
import gestao.api.core.domain.entity.Ticket;

@Service
public class ResponseTicketMapper {
  
  public ResponseTicketDto execute(Ticket ticket){
    ResponseTicketDto ticketDto = new ResponseTicketDto();

    ticketDto.setTicket_id(ticket.getId());
    ticketDto.setVaga_id(ticket.getVagaID());
    ticketDto.setPlaca(ticket.getPlaca());
    ticketDto.setData_de_entrada(ticket.getDataDeEntrada());
    ticketDto.setHora_de_entrada(ticket.getHoraDeEntrada());

    return ticketDto;
  }
}
