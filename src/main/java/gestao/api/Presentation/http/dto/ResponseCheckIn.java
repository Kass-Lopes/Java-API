package gestao.api.Presentation.http.dto;

import java.util.UUID;

public class ResponseCheckIn{
  private String placa;
  private UUID id;
  public String getPlaca() {
    return placa;
  }
  public void setPlaca(String placa) {
    this.placa = placa;
  }
  public UUID getId() {
    return id;
  }
  public void setId(UUID id) {
    this.id = id;
  }
}
