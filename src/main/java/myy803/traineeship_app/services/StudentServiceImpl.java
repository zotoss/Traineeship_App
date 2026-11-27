package myy803.traineeship_app.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.StudentMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;

@Service 
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentMapper studentMapper; 
    @Autowired 
    TraineeshipPositionsMapper positionsMapper;

   
    public Student retrieveStudentProfile(String username) {
        Student student = studentMapper.findByUsername(username);
        if (student == null) {

            student = new Student(username);
        }
        return student;
    }

    public void saveProfile(Student student) {
        student.setLookingForTraineeship(true);
        studentMapper.save(student);
    }
    
    
    public void addLogbookEntry(String studentUsername, int positionId, String entry) {
		
        TraineeshipPosition position = positionsMapper.findById(positionId)
                .orElseThrow(() -> new RuntimeException("Position not found with ID: " + positionId));

     
        if (!position.getStudent().getUsername().equals(studentUsername)) {
            throw new RuntimeException("Position does not belong to this student.");
        }

        String updatedLogbook = (position.getStudentLogbook() == null || position.getStudentLogbook().isEmpty())
                ? entry
                : position.getStudentLogbook() + "\n" + entry;
        position.setStudentLogbook(updatedLogbook);
        positionsMapper.save(position);
    }
    
    public String getLogbook(int positionId) {
        TraineeshipPosition position = positionsMapper.findById(positionId)
                .orElseThrow(() -> new RuntimeException("Position not found with ID: " + positionId));

        return position.getStudentLogbook() != null ? position.getStudentLogbook() : "";
    }
    
   
}