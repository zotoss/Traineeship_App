package myy803.traineeship_app.services;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Company;
import myy803.traineeship_app.domain.Evaluation;
import myy803.traineeship_app.domain.EvaluationType;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.CompanyMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;

@Service
public class CompanyServiceImpl implements CompanyService{

    @Autowired
    private CompanyMapper companyMapper;
    
  
    @Autowired
    private TraineeshipPositionsMapper positionsMapper; 

   
    public Company retrieveCompanyProfile(String username) {
        Company company = companyMapper.findByUsername(username);
        if (company == null) {
            company = new Company(username);
        }
        return company;
    }

  
    public void saveProfile(Company company) {
        companyMapper.save(company);
    }
    

    public List<TraineeshipPosition> getAvailablePositions(String username) {
        Company company = companyMapper.findByUsername(username);
        List<TraineeshipPosition> allPositions = company.getAvailablePositions();
        return allPositions.stream()
                .filter(TraineeshipPosition::getIsAvailable) 
                .toList(); 
    }
    
 
    public void savePosition(String username, TraineeshipPosition position) {
        Company company = companyMapper.findByUsername(username);
        position.setCompany(company);
        company.addPosition(position);
        
        positionsMapper.save(position); 
    }
    
    
    public List<TraineeshipPosition> retrieveAssignedPositions(String username){
		Company company = companyMapper.findByUsername(username);
		
		if (company != null) { 
	        List<TraineeshipPosition> positions = positionsMapper.findAssignedPositionsByUsername(username);
	        return positions;
	    }
		return Collections.emptyList(); 
	}
    
    
    public void deleteTraineeshipPosition(String username, int id) {
	    Company company = companyMapper.findByUsername(username);
	    TraineeshipPosition position = positionsMapper.findById(id)
	            .orElseThrow(() -> new RuntimeException("Position not found"));

	    if (position.getCompany().equals(company)) {
	        position.setIsAvailable(false);
	        positionsMapper.save(position);
	        System.out.println("Position " + position.getTitle() + " is now marked as unavailable.");
	    } else {
	        throw new RuntimeException("Position does not belong to this company.");
	    }
	}
    
    public void submitEvaluation(
            String username, 
            int positionId, 
            int motivation, 
            int effectiveness, 
            int efficiency) {


        Company company = companyMapper.findByUsername(username);
               
        TraineeshipPosition position = positionsMapper.findById(positionId) 
                .orElseThrow(() -> new RuntimeException("Position not found"));

        if (!position.getCompany().equals(company)) {
            throw new RuntimeException("Position does not belong to this company.");
        }

        if (motivation < 1 || motivation > 5 || effectiveness < 1 || effectiveness > 5 || efficiency < 1 || efficiency > 5) {
             throw new IllegalArgumentException("Evaluation scores must be between 1 and 5.");
        }

        Evaluation evaluation = new Evaluation();
        evaluation.setEvaluationType(EvaluationType.COMPANY_EVALUATION); 
        evaluation.setMotivation(motivation); 
        evaluation.setEffectiveness(effectiveness);
        evaluation.setEfficiency(efficiency);
        

        position.addEvaluation(evaluation); 
        

        positionsMapper.save(position); 
        
        System.out.println("Company Evaluation successfully submitted for Position ID: " + positionId);
    }
    
}