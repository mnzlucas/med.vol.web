package med.voll.web_application.domain.consulta;

import jakarta.persistence.*;
import med.voll.web_application.domain.medico.Medico;

import java.time.LocalDateTime;

@Entity
@Table(name = "consultas")
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    private Medico medico;

    @Column(name = "dataconsulta")
    private LocalDateTime dataConsulta;

    @Deprecated
    public Consulta(){}

    public Consulta(Medico medico, DadosAgendamentoConsulta dados) {
        modificarDados(medico, dados);
    }

    public void modificarDados(Medico medico, DadosAgendamentoConsulta dados) {
        this.medico = medico;
        this.paciente = dados.paciente();
        this.dataConsulta = dados.dataConsulta();
    }

    public Long getId() {
        return id;
    }

    public String getPaciente() {
        return paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public LocalDateTime getDataConsulta() {
        return dataConsulta;
    }

}
