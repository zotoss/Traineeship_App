package myy803.traineeship_app.services;


import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Student;



public interface StudentService {
	public Student retrieveStudentProfile(String username);
	public void saveProfile(Student student);
	public void addLogbookEntry(String studentUsername, int positionId, String entry);
	public String getLogbook(int positionId);

   
}