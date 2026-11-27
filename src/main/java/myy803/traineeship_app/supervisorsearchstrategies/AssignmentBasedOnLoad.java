package myy803.traineeship_app.supervisorsearchstrategies;

import java.util.List;

import org.springframework.stereotype.Component;

import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;


@Component
public class AssignmentBasedOnLoad extends AbstractSupervisorAssignmentTemplate {
	


	@Override
	protected Professor findCandidateSupervisor(TraineeshipPosition position, List<Professor> professors) {
		
		if (professors.isEmpty()) {
            return null;
        }


		Professor candidateSupervisor = professors.get(0);
		for(Professor professor : professors) {
			if(professor.compareLoad(candidateSupervisor) >= 0) { 
				candidateSupervisor = professor;
			}
		}
		
		return candidateSupervisor;
	}

}