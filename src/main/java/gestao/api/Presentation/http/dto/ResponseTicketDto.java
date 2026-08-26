package gestao.api.Presentation.http.dto;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"ticket_id", "vaga_id", "placa", "data_de_entrada", "hora_de_entrada"})
public class ResponseTicketDto {
  public UUID ticket_id;
  public UUID vaga_id;
  public String placa;
  public String data_de_entrada;
  public String hora_de_entrada;

  public UUID getTicket_id() {
    return ticket_id;
  }
  public void setTicket_id(UUID ticket_id) {
    this.ticket_id = ticket_id;
  }
  public UUID getVaga_id() {
    return vaga_id;
  }
  public void setVaga_id(UUID vaga_id) {
    this.vaga_id = vaga_id;
  }
  public String getPlaca() {
    return placa;
  }
  public void setPlaca(String placa) {
    this.placa = placa;
  }
  public String getData_de_entrada() {
    return data_de_entrada;
  }
  public void setData_de_entrada(String data_de_entrada) {
    this.data_de_entrada = data_de_entrada;
  }
  public String getHora_de_entrada() {
    return hora_de_entrada;
  }
  public void setHora_de_entrada(String hora_de_entrada) {
    this.hora_de_entrada = hora_de_entrada;
  }
}
