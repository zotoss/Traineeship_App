package myy803.traineeship_app.services;


import java.util.List;

import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Company;
import myy803.traineeship_app.domain.TraineeshipPosition;



public interface CompanyService {
	public Company retrieveCompanyProfile(String username);
	public void saveProfile(Company company);
	public List<TraineeshipPosition> getAvailablePositions(String username);
	public void savePosition(String username, TraineeshipPosition position);
	public List<TraineeshipPosition> retrieveAssignedPositions(String username);
	public void deleteTraineeshipPosition(String username, int id);
	public void submitEvaluation(String username, int positionId, int motivation, int effectiveness, int efficiency);
	
    
}