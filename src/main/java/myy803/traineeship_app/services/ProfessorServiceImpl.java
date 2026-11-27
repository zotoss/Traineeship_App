package myy803.traineeship_app.services;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Evaluation;
import myy803.traineeship_app.domain.EvaluationType;
import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.mappers.ProfessorMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;
import myy803.traineeship_app.domain.TraineeshipPosition;

@Service
public class ProfessorServiceImpl implements ProfessorService {

    @Autowired
    private ProfessorMapper professorMapper; 

    @Autowired
    private TraineeshipPositionsMapper positionsMapper;



    public Professor retrieveProfessorProfile(String username) {
        Professor professor = professorMapper.findByUsername(username);
        if (professor == null) {
            professor = new Professor(username);
        }
        return professor;
    }
    
    public void saveProfile(Professor professor) {

        professorMapper.save(professor);
    }
    
    public List<TraineeshipPosition> superviseList(String username){
		Professor professor = professorMapper.findByUsername(username);
		
		if (professor != null) {
	        
	        List<TraineeshipPosition> positions = professor.getSupervisedPositions();
	        return positions;
		}
		return Collections.emptyList(); 
	}
    
    public void submitProfessorEvaluation(
            String username, 
            int positionId, 
            int motivation, 
            int effectiveness, 
            int efficiency,
            int facilities,
            int guidance) {


        TraineeshipPosition position = positionsMapper.findById(positionId)
                .orElseThrow(() -> new RuntimeException("Position not found"));
                
        Professor professor = professorMapper.findByUsername(username);


        if (position.getSupervisor() == null || !position.getSupervisor().equals(professor)) {
            throw new RuntimeException("Professor is not the supervisor for this position.");
        }

        if (motivation < 1 || motivation > 5 || effectiveness < 1 || effectiveness > 5 || 
            efficiency < 1 || efficiency > 5 || facilities < 1 || facilities > 5 || guidance < 1 || guidance > 5) {
             throw new IllegalArgumentException("All evaluation scores must be between 1 and 5.");
        }

        Evaluation evaluation = new Evaluation();
        evaluation.setEvaluationType(EvaluationType.PROFESSOR_EVALUATION); 

        evaluation.setMotivation(motivation); 
        evaluation.setEffectiveness(effectiveness);
        evaluation.setEfficiency(efficiency);

        evaluation.setFacilities(facilities);
        evaluation.setGuidance(guidance);

        position.addEvaluation(evaluation); 

        positionsMapper.save(position); 
        
        System.out.println("Professor Evaluation submitted for Position ID: " + positionId);
    }    
}