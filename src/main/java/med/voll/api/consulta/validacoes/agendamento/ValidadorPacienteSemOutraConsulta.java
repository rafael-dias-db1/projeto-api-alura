package med.voll.api.consulta.validacoes.agendamento;

import med.voll.api.consulta.ConsultaRepository;
import med.voll.api.consulta.DadosAgendamentoConsulta;
import med.voll.api.infra.exception.ValidacaoException;
import med.voll.api.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorPacienteSemOutraConsulta implements ValidadorAgendamentoDeConsulta{

    @Autowired
    private PacienteRepository repository;

    @Autowired
    private ConsultaRepository consultarepository;

    public void validar(DadosAgendamentoConsulta dados){
        var primeiroHorario = dados.data().withHour(7);
        var segundoHorario = dados.data().withHour(18);
        var pacienteComConsultaNoDia = consultarepository.existsByPacienteIdAndDataBetween
                (dados.idPaciente(), primeiroHorario, segundoHorario);

        if(pacienteComConsultaNoDia){
            throw new ValidacaoException("Paciente já possui uma consulta nesse dia");
        }
    }
}
