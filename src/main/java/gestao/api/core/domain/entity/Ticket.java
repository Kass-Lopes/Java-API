package gestao.api.core.domain.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ticket")
public class Ticket {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  public UUID id;

  @Column(nullable = false)
  public String placa;

  @Column(nullable = false)
  public UUID vagaID;
  
  @Column(nullable = false)
  public String dataDeEntrada;

  @Column(nullable = false)
  public String horaDeEntrada;

  @OneToOne
  @JoinColumn(name = "vaga_id")
  private Vaga vaga;

  

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }
  
  public String getPlaca() {
    return placa;
  }

  public void setPlaca(String placa) {
    this.placa = placa;
  }

  public UUID getVagaID() {
    return vagaID;
  }

  public void setVagaID(UUID vagaID) {
    this.vagaID = vagaID;
  }

  public String getDataDeEntrada() {
    return dataDeEntrada;
  }

  public void setDataDeEntrada(String dataDeEntrada) {
    this.dataDeEntrada = dataDeEntrada;
  }

  public String getHoraDeEntrada() {
    return horaDeEntrada;
  }

  public void setHoraDeEntrada(String horaDeEntrada) {
    this.horaDeEntrada = horaDeEntrada;
  }

  public Vaga getVaga() {
    return vaga;
  }

  public void setVaga(Vaga vaga) {
    this.vaga = vaga;
  }


}
