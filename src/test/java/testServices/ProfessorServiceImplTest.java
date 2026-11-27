package testServices;


import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.domain.Evaluation;
import myy803.traineeship_app.domain.EvaluationType;
import myy803.traineeship_app.mappers.ProfessorMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;
import myy803.traineeship_app.services.ProfessorService;
import myy803.traineeship_app.services.ProfessorServiceImpl;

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
class ProfessorServiceImplTest {

    @Mock
    private ProfessorMapper professorMapper;

    @Mock
    private TraineeshipPositionsMapper positionsMapper;

    @InjectMocks
    private ProfessorServiceImpl professorService;

    private Professor mockProfessor;
    private TraineeshipPosition mockPosition;

    @BeforeEach
    void setUp() {
        mockProfessor = new Professor("prof_user");
        mockProfessor.setProfessorName("Dr. Smith");
        
        mockPosition = new TraineeshipPosition();
        mockPosition.setId(10);
        mockPosition.setSupervisor(mockProfessor);
        mockProfessor.setSupervisedPositions(Arrays.asList(mockPosition));
    }

  
    @Test
    void testSubmitProfessorEvaluation_Success() {
   
        when(positionsMapper.findById(10)).thenReturn(Optional.of(mockPosition));
        when(professorMapper.findByUsername("prof_user")).thenReturn(mockProfessor);

    
        professorService.submitProfessorEvaluation("prof_user", 10, 5, 5, 5, 4, 4);

   
        verify(positionsMapper, times(1)).save(mockPosition);
        assertEquals(1, mockPosition.getEvaluations().size());
        Evaluation evaluation = mockPosition.getEvaluations().get(0);
        assertEquals(EvaluationType.PROFESSOR_EVALUATION, evaluation.getEvaluationType());
        assertEquals(5, evaluation.getMotivation());
    }

    @Test
    void testSubmitProfessorEvaluation_InvalidScore() {

        when(positionsMapper.findById(10)).thenReturn(Optional.of(mockPosition));
        when(professorMapper.findByUsername("prof_user")).thenReturn(mockProfessor);

        assertThrows(IllegalArgumentException.class, () -> {
            professorService.submitProfessorEvaluation("prof_user", 10, 6, 5, 5, 5, 5); 
        });

        verify(positionsMapper, never()).save(any(TraineeshipPosition.class));
    }
    

    @Test
    void testSuperviseList_Success() {
       
        when(professorMapper.findByUsername("prof_user")).thenReturn(mockProfessor);


        List<TraineeshipPosition> positions = professorService.superviseList("prof_user");

     
        assertEquals(1, positions.size());
        assertEquals(10, positions.get(0).getId());
    }
}