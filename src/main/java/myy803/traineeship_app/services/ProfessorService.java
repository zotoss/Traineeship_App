package myy803.traineeship_app.services;


import java.util.List;
import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;


public interface ProfessorService {
	public Professor retrieveProfessorProfile(String username);
	public void saveProfile(Professor professor);
	public List<TraineeshipPosition> superviseList(String username);
	public void submitProfessorEvaluation(String username, int positionId, int motivation, int effectiveness, int efficiency,int facilities,int guidance);
	
}