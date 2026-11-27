package myy803.traineeship_app.searchstrategies;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.traineeship_app.domain.Company;
import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.CompanyMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper; 

@Component
public class SearchBasedOnAverageGrade extends AbstractPositionsSearchTemplate {
    

    @Autowired
    private TraineeshipPositionsMapper positionsMapper;

    @Override
    protected List<TraineeshipPosition> findMatchingPositions(Student applicant) {
        
        // ΧΡΗΣΗ ΤΗΣ ΜΕΤΑΒΛΗΤΗΣ:
        double applicantAvgGrade = applicant.getAvgGrade();
        
        List<TraineeshipPosition> matchingPositions = new ArrayList<>();
        

        if (applicantAvgGrade >= 8.0) {
                   
            List<TraineeshipPosition> researchPositions = positionsMapper.findByTopicsContainingAndIsAssignedFalse(
                "Research" 
            );
            List<TraineeshipPosition> advancedPositions = positionsMapper.findByTopicsContainingAndIsAssignedFalse(
                "Advanced"
            );
            
            matchingPositions.addAll(researchPositions);
            matchingPositions.addAll(advancedPositions);
            
        } else if (applicantAvgGrade >= 6.0) {

            List<TraineeshipPosition> allAvailablePositions = positionsMapper.findByIsAvailableTrue();
            matchingPositions.addAll(allAvailablePositions.stream()
                .filter(position -> !position.isAssigned())
                .collect(Collectors.toList()));
            
        } 

        return new ArrayList<>(new java.util.HashSet<>(matchingPositions));
    }
}