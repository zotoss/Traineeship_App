package myy803.traineeship_app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.StudentMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;

@Service
public class CommitteeServiceImpl implements CommitteeService {


    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private TraineeshipPositionsMapper positionsMapper; 


    public List<Student> listTraineeshipApplications() {
        return studentMapper.findByLookingForTraineeshipTrue();
    }
    

    public void assignPosition(Integer positionId, String studentUsername) {
        Student student = studentMapper.findByUsername(studentUsername);
		TraineeshipPosition position = positionsMapper.findById(positionId).get();
		position.setAssigned(true);
		position.setStudent(student);
		
		student.setAssignedTraineeship(position);
		student.setLookingForTraineeship(false);
		
		positionsMapper.save(position);
        studentMapper.save(student); 
    }
    
    
}