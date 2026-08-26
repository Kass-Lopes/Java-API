package gestao.api.Presentation.http.dto;

public class EntradaDto {
  public String placa;
  public String horaDeEntrada;
  public String dataDeEntrada;

  public String getPlaca() {
    return placa;
  }

  public void setPlaca(String placa) {
    this.placa = placa;
  }

  public String getHoraDeEntrada() {
    return horaDeEntrada;
  }

  public void setHoraDeEntrada(String horaDeEntrada) {
    this.horaDeEntrada = horaDeEntrada;
  }

  public String getDataDeEntrada() {
    return dataDeEntrada;
  }

  public void setDataDeEntrada(String dataDeEntrada) {
    this.dataDeEntrada = dataDeEntrada;
  }
}
