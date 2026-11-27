package myy803.traineeship_app.searchstrategies;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.StudentMapper;

// Η κλάση πρέπει να είναι abstract
public abstract class AbstractPositionsSearchTemplate implements PositionsSearchStrategy {

    @Autowired
    protected StudentMapper studentMapper; 

    // 1. Το Template Method (Ορίζει τον σκελετό του αλγορίθμου)
    @Override
    public final List<TraineeshipPosition> search(String applicantUsername) {
      
        Student applicant = studentMapper.findByUsername(applicantUsername);
        Set<TraineeshipPosition> matchingPositionsSet = new HashSet<>();
        
  

        List<TraineeshipPosition> results = findMatchingPositions(applicant);
        

        matchingPositionsSet.addAll(results);
        
        return new ArrayList<>(matchingPositionsSet);
    }
    

    protected abstract List<TraineeshipPosition> findMatchingPositions(Student applicant);
}