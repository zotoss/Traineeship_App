package testControllers;

import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import myy803.traineeship_app.controllers.ProfessorController;
import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.services.ProfessorService;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ProfessorControllerTest {

    @Mock
    private ProfessorService professorService;

    @Mock
    private Model model;

    @Mock
    private SecurityContext securityContext;
    
    @Mock
    private Authentication authentication;

    @InjectMocks
    private ProfessorController professorController;

    private final String USERNAME = "prof_user";
    private Professor mockProfessor;
    private MockedStatic<SecurityContextHolder> mockStaticSecurityContextHolder;


    @BeforeEach
    void setUp() {
        mockProfessor = new Professor(USERNAME);
        
        // Setup mock for SecurityContextHolder (static mock)
        mockStaticSecurityContextHolder = Mockito.mockStatic(SecurityContextHolder.class);
        mockStaticSecurityContextHolder.when(SecurityContextHolder::getContext).thenReturn(securityContext);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn(USERNAME);
    }
    
    @AfterEach
    void tearDown() {
        mockStaticSecurityContextHolder.close();
    }

    @Test
    void testGetProfessorDashboard_ReturnsDashboardView() {
        String view = professorController.getProfessorDashboard();
        assertEquals("professor/dashboard", view);
    }

    @Test
    void testRetrieveProfessorProfile_AddsProfessorToModelAndReturnsProfileView() {
        when(professorService.retrieveProfessorProfile(USERNAME)).thenReturn(mockProfessor);
        
        String view = professorController.retrieveProfessorProfile(model);
        
        verify(model, times(1)).addAttribute("professor", mockProfessor);
        assertEquals("professor/profile", view);
    }

    @Test
    void testSaveProfile_CallsServiceAndRedirectsToDashboard() {
        String view = professorController.saveProfile(mockProfessor, model);
        
        verify(professorService, times(1)).saveProfile(mockProfessor);
        assertEquals("professor/dashboard", view);
    }
    
    @Test
    void testSuperviseList_Success_ReturnsSuperviseListView() {
        TraineeshipPosition p1 = new TraineeshipPosition();
        List<TraineeshipPosition> positions = Arrays.asList(p1);
        when(professorService.superviseList(USERNAME)).thenReturn(positions);

        String view = professorController.superviseList(model);
        
        verify(model, times(1)).addAttribute("supervisedPositions", positions);
        assertEquals("professor/superviseList", view);
    }
    
    @Test
    void testShowEvaluationForm_ReturnsFormView() {
        String view = professorController.showEvaluationForm(5, model);
        
        verify(model, times(1)).addAttribute("positionId", 5);
        assertEquals("professor/professor_evaluation_form", view);
    }

    @Test
    void testSubmitEvaluation_Success_RedirectsToDashboardWithSuccess() {
        // Arrange
        doNothing().when(professorService).submitProfessorEvaluation(USERNAME, 1, 5, 5, 5, 5, 5);

        // Act
        String view = professorController.submitEvaluation(1, 5, 5, 5, 5, 5, model);

        // Assert
        verify(professorService, times(1)).submitProfessorEvaluation(USERNAME, 1, 5, 5, 5, 5, 5);
        assertEquals("redirect:/professor/dashboard?success=true", view);
    }
    
    @Test
    void testSubmitEvaluation_Failure_RedirectsToDashboardWithError() {
        // Arrange
        doThrow(new RuntimeException("Error")).when(professorService)
            .submitProfessorEvaluation(USERNAME, 1, 5, 5, 5, 5, 5);

        // Act
        String view = professorController.submitEvaluation(1, 5, 5, 5, 5, 5, model);

        // Assert
        verify(model, times(1)).addAttribute("errorMessage", "Error");
        assertEquals("redirect:/professor/dashboard?error=true", view);
    }
}