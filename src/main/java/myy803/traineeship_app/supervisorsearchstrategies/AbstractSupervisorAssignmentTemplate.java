package myy803.traineeship_app.supervisorsearchstrategies;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.ProfessorMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;

// Η κλάση πρέπει να είναι abstract
public abstract class AbstractSupervisorAssignmentTemplate implements SupervisorAssignmentStrategy {

	@Autowired
	protected TraineeshipPositionsMapper positionsMapper;
	
	@Autowired
	protected ProfessorMapper professorMapper;
	

	@Override
	public final void assign(Integer positionId) {
		Optional<TraineeshipPosition> positionOpt = positionsMapper.findById(positionId);
        if (positionOpt.isEmpty()) {
            return;
        }
        TraineeshipPosition position = positionOpt.get();
		List<Professor> professors = professorMapper.findAll();
		Professor candidateSupervisor = findCandidateSupervisor(position, professors);
		
		if (candidateSupervisor != null) {
			position.setSupervisor(candidateSupervisor);
			candidateSupervisor.addPosition(position); 
			positionsMapper.save(position);
		} else {

        }
	}

	protected abstract Professor findCandidateSupervisor(TraineeshipPosition position, List<Professor> professors);
}