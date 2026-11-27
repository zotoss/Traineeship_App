package testServices;

import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.StudentMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;
import myy803.traineeship_app.services.CommitteeService;
import myy803.traineeship_app.services.CommitteeServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommitteeServiceImplTest {

    @Mock
    private StudentMapper studentMapper;

    @Mock
    private TraineeshipPositionsMapper positionsMapper;

    @InjectMocks
    private CommitteeServiceImpl committeeService; 

    private Student student1;
    private TraineeshipPosition position1;

    @BeforeEach
    void setUp() {
        // Setup common test data
        student1 = new Student("user_stud1");
        student1.setLookingForTraineeship(true);
        student1.setStudentName("Alice Smith");

        position1 = new TraineeshipPosition();
        position1.setId(101);
        position1.setAssigned(false);
    }

   
    @Test
    void υ() {

        Student student2 = new Student("user_stud2");
        student2.setLookingForTraineeship(true);
        List<Student> expectedApplicants = Arrays.asList(student1, student2);
        

        when(studentMapper.findByLookingForTraineeshipTrue()).thenReturn(expectedApplicants);

  
        List<Student> actualApplicants = committeeService.listTraineeshipApplications();

   
        assertNotNull(actualApplicants, "The list should not be null");
        assertEquals(2, actualApplicants.size(), "Should return exactly two applicants");
        assertEquals("user_stud1", actualApplicants.get(0).getUsername());
        
       
        verify(studentMapper, times(1)).findByLookingForTraineeshipTrue();
    }
    

    @Test
    void testAssignPosition_Success() {

        Integer positionId = 101;
        String studentUsername = "user_stud1";

   
        when(studentMapper.findByUsername(studentUsername)).thenReturn(student1);
        when(positionsMapper.findById(positionId)).thenReturn(Optional.of(position1));
        
    
        assertFalse(position1.isAssigned());
        assertTrue(student1.isLookingForTraineeship());
        assertNull(student1.getAssignedTraineeship());

    
        committeeService.assignPosition(positionId, studentUsername);

     
        assertTrue(position1.isAssigned(), "Position should be marked as assigned"); 
        assertFalse(student1.isLookingForTraineeship(), "Student should stop looking for traineeship");
        assertEquals(position1, student1.getAssignedTraineeship(), "Position should be linked to student"); 
        assertEquals(student1, position1.getStudent(), "Student should be linked to position"); 



        verify(positionsMapper, times(1)).save(position1);
        verify(studentMapper, times(1)).save(student1);
    }
    

    @Test
    void testAssignPosition_PositionNotFound() {
        // Arrange
        Integer positionId = 999;
        String studentUsername = "user_stud1";
        
        when(studentMapper.findByUsername(studentUsername)).thenReturn(student1);
        when(positionsMapper.findById(positionId)).thenReturn(Optional.empty()); 
        
        
        assertThrows(java.util.NoSuchElementException.class, () -> {
            committeeService.assignPosition(positionId, studentUsername);
        }, "Should throw NoSuchElementException when position is not found.");


        verify(positionsMapper, never()).save(any(TraineeshipPosition.class));
        verify(studentMapper, never()).save(any(Student.class));
    }
}