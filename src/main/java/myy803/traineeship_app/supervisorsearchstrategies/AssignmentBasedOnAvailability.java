package myy803.traineeship_app.supervisorsearchstrategies;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;

@Component
public class AssignmentBasedOnAvailability extends AbstractSupervisorAssignmentTemplate {

    @Override
    protected Professor findCandidateSupervisor(TraineeshipPosition position, List<Professor> professors) {
        
        if (professors.isEmpty()) {
            return null;
        }
        

        Optional<Professor> lightestLoadProfessor = professors.stream()
            .filter(p -> p != null) 
            .min(Comparator.comparingInt(p -> p.getSupervisedPositions().size())); 
            
        return lightestLoadProfessor.orElse(null);
    }
}