package testServices;


import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.StudentMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;
import myy803.traineeship_app.services.StudentService;
import myy803.traineeship_app.services.StudentServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentMapper studentMapper;

    @Mock
    private TraineeshipPositionsMapper positionsMapper;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student mockStudent;
    private TraineeshipPosition mockPosition;

    @BeforeEach
    void setUp() {
        mockStudent = new Student("stud_user");
        mockStudent.setStudentName("John Doe");
        
        mockPosition = new TraineeshipPosition();
        mockPosition.setId(30);
        mockPosition.setStudent(mockStudent);
        mockPosition.setStudentLogbook("Initial entry.");
    }


    @Test
    void testAddLogbookEntry_AppendSuccess() {
        
        when(positionsMapper.findById(30)).thenReturn(Optional.of(mockPosition));

        String newEntry = "Second entry.";
        String expectedLogbook = "Initial entry.\nSecond entry.";

  
        studentService.addLogbookEntry("stud_user", 30, newEntry);

    
        assertEquals(expectedLogbook, mockPosition.getStudentLogbook());
        verify(positionsMapper, times(1)).save(mockPosition);
    }

    @Test
    void testGetLogbook_Success() {
  
        when(positionsMapper.findById(30)).thenReturn(Optional.of(mockPosition));


        String logbook = studentService.getLogbook(30);

 
        assertEquals("Initial entry.", logbook);
    }

    @Test
    void testSaveProfile_SetsLookingForTraineeship() {

        studentService.saveProfile(mockStudent);

        assertTrue(mockStudent.isLookingForTraineeship());
        verify(studentMapper, times(1)).save(mockStudent);
    }
}