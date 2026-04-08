package med.voll.api.consulta.validacoes.agendamento;

import med.voll.api.consulta.ConsultaRepository;
import med.voll.api.consulta.DadosAgendamentoConsulta;
import med.voll.api.infra.exception.ValidacaoException;
import med.voll.api.medico.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorLimiteConsultasMedico implements ValidadorAgendamentoDeConsulta{

    @Autowired
    private MedicoRepository repository;
    @Autowired
    private ConsultaRepository consultaRepository;

    public void validar(DadosAgendamentoConsulta dados){
        if (dados.idMedico() == null) {
            return;
        }

        int limiteConsultas = 10;
        var antesDaAberturaDaClinica = dados.data().withHour(7);
        var depoisDaAberturaDaClinica = dados.data().withHour(18);
        var consultasMedico = consultaRepository.countByMedico_IdAndDataBetween
                (dados.idMedico(), antesDaAberturaDaClinica, depoisDaAberturaDaClinica);

        if(consultasMedico >= limiteConsultas){
            throw new ValidacaoException("Médico atingiu seu limite de consultas no dia");
        }
    }
}
