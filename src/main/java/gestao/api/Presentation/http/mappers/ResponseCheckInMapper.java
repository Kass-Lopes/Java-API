package gestao.api.Presentation.http.mappers;

import gestao.api.Presentation.http.dto.ResponseCheckIn;
import gestao.api.core.domain.entity.Ticket;

public class ResponseCheckInMapper {
  public static ResponseCheckIn execute(Ticket ticket){
    ResponseCheckIn dto = new ResponseCheckIn();
    dto.setId(ticket.getId());
    dto.setPlaca(ticket.getPlaca());
    return dto;
  }
}
