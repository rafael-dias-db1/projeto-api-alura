package med.voll.api.consulta.validacoes.agendamento;

import med.voll.api.consulta.DadosAgendamentoConsulta;
import med.voll.api.infra.exception.ValidacaoException;
import med.voll.api.medico.MedicoRepository;

//@Component
public class ValidadorMedicoAtivo implements ValidadorAgendamentoDeConsulta{

    //@Autowired
    private MedicoRepository repository;

    public void validar(DadosAgendamentoConsulta dados){

        if(dados.idMedico() == null){
            return;
        }

        var medicoEstaAtivo = repository.findAtivoById(dados.idPaciente());

        if(!medicoEstaAtivo){
            throw new ValidacaoException("Consulta não pode ser agendada com medico indisponivel");
        }
    }
}
