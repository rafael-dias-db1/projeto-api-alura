package med.voll.api.consulta;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    long countByMedico_IdAndDataBetween(
            Long medicoId,
            LocalDateTime inicio,
            LocalDateTime fim
    );

    Boolean existsByMedicoIdAndDataAndMotivoCancelamentoIsNull(Long idMedico, LocalDateTime data);
    //Boolean existsByMedicoIdAndData(Long idMedico, LocalDateTime data);

    Boolean existsByPacienteIdAndDataBetween
            (Long idPaciente, LocalDateTime primeiroHorario, LocalDateTime segundoHorario);

    /*@Query("""
            select c.id
            from Consulta c
            where
            c.id = :idConsulta
            """)
    Boolean findAllByAtivoTrue(Long idConsulta);*/
}
