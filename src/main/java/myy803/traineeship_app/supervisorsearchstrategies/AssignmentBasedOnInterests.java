package myy803.traineeship_app.supervisorsearchstrategies;

import java.util.List;

import org.springframework.stereotype.Component;

import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;
// REMOVED: Imports for Mappers (inherited)

@Component
// Κληρονομεί από την abstract template
public class AssignmentBasedOnInterests extends AbstractSupervisorAssignmentTemplate {
	
	// REMOVED: Autowired Mappers (inherited)
	
	@Override
	// Υλοποιούμε μόνο το abstract βήμα του αλγορίθμου που διαφέρει
	protected Professor findCandidateSupervisor(TraineeshipPosition position, List<Professor> professors) {
		
		String[] topics = position.getTopics().split("[,\\s+\\.]");
		Professor candidateSupervisor = null;
		
		// Λογική εύρεσης βάσει interests
		for(Professor professor : professors) {
			if(professor.match(topics) == true)
				candidateSupervisor = professor; // Αυτή η λογική χρειάζεται βελτίωση, αλλά διατηρείται ως έχει
		}
		
		return candidateSupervisor;
	}

}