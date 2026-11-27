package testControllers;


import myy803.traineeship_app.controllers.CommitteeController;
import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.searchstrategies.PositionsSearchFactory;
import myy803.traineeship_app.searchstrategies.PositionsSearchStrategy;
import myy803.traineeship_app.services.CommitteeService;
import myy803.traineeship_app.supervisorsearchstrategies.SupervisorAssigmentFactory;
import myy803.traineeship_app.supervisorsearchstrategies.SupervisorAssignmentStrategy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommitteeControllerTest {

    @Mock
    private PositionsSearchFactory positionsSearchFactory;

    @Mock
    private SupervisorAssigmentFactory supervisorAssigmentFactory;

    @Mock
    private CommitteeService committeeService;

    @Mock
    private Model model;

    @Mock
    private PositionsSearchStrategy mockSearchStrategy;
    
    @Mock
    private SupervisorAssignmentStrategy mockAssignmentStrategy;

    @InjectMocks
    private CommitteeController committeeController;

    private final String STUDENT_USERNAME = "applicant1";
    private final Integer POSITION_ID = 10;
    
    @Test
    void testGetCommitteeDashboard_ReturnsDashboardView() {
        String view = committeeController.getCommitteeDashboard();
        assertEquals("committee/dashboard", view);
    }

    @Test
    void testListTraineeshipApplications_Success_ReturnsView() {
        List<Student> applicants = Arrays.asList(new Student("s1"));
        when(committeeService.listTraineeshipApplications()).thenReturn(applicants);

        String view = committeeController.listTraineeshipApplications(model);

        verify(model, times(1)).addAttribute("traineeship_applications", applicants);
        assertEquals("committee/traineeship_applications", view);
    }
    
    @Test
    void testFindPositions_CallsSearchStrategyAndReturnsView() {
        TraineeshipPosition p1 = new TraineeshipPosition();
        List<TraineeshipPosition> positions = Arrays.asList(p1);
        
        when(positionsSearchFactory.create("location")).thenReturn(mockSearchStrategy);
        when(mockSearchStrategy.search(STUDENT_USERNAME)).thenReturn(positions);

        String view = committeeController.findPositions(STUDENT_USERNAME, "location", model);

        verify(model, times(1)).addAttribute("positions", positions);
        verify(model, times(1)).addAttribute("student_username", STUDENT_USERNAME);
        assertEquals("committee/available_positions", view);
    }
    
    @Test
    void testAssignPosition_CallsServiceAndRedirectsToSupervisorAssignment() {
        // Arrange
        doNothing().when(committeeService).assignPosition(POSITION_ID, STUDENT_USERNAME);

        // Act
        String view = committeeController.assignPosition(POSITION_ID, STUDENT_USERNAME, model);

        // Assert
        verify(committeeService, times(1)).assignPosition(POSITION_ID, STUDENT_USERNAME);
        verify(model, times(1)).addAttribute("position_id", POSITION_ID);
        assertEquals("committee/supervisor_assignment", view);
    }
    
    @Test
    void testAssignSupervisor_CallsStrategyAndRedirectsToDashboard() {
        // Arrange
        when(supervisorAssigmentFactory.create("load")).thenReturn(mockAssignmentStrategy);
        doNothing().when(mockAssignmentStrategy).assign(POSITION_ID);

        // Act
        String view = committeeController.assignSupervisor(POSITION_ID, "load", model);

        // Assert
        verify(mockAssignmentStrategy, times(1)).assign(POSITION_ID);
        assertEquals("committee/dashboard", view);
    }
}