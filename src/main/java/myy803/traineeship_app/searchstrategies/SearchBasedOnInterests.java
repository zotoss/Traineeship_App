package myy803.traineeship_app.searchstrategies;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
// REMOVED: import myy803.traineeship_app.mappers.StudentMapper; // Κληρονομείται από το Template
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;

@Component
public class SearchBasedOnInterests extends AbstractPositionsSearchTemplate { 
    
    @Autowired
    private TraineeshipPositionsMapper positionsMapper;
    
    
    @Override
    protected List<TraineeshipPosition> findMatchingPositions(Student applicant) {
        
        Set<TraineeshipPosition> matchingPositionsSet = new HashSet<>();
        

        String[] interests = applicant.getInterests().split("[,\\s+\\.]");
        for(int i = 0; i < interests.length; i++) {
            List<TraineeshipPosition> positions = positionsMapper.findByTopicsContainingAndIsAssignedFalse(
                    interests[i]
            );
            matchingPositionsSet.addAll(positions);
        }
        
  
        return new ArrayList<TraineeshipPosition>(matchingPositionsSet);
    }
}