package myy803.traineeship_app.services;

import java.util.List;

import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Student;



public interface CommitteeService {
	
	public List<Student> listTraineeshipApplications();
	public void assignPosition(Integer positionId, String studentUsername);
}