package testControllers;

import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import myy803.traineeship_app.controllers.CompanyController;
import myy803.traineeship_app.domain.Company;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.searchstrategies.PositionsSearchFactory;
import myy803.traineeship_app.services.CompanyService;
import myy803.traineeship_app.supervisorsearchstrategies.SupervisorAssigmentFactory;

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
class CompanyControllerTest {

    @Mock
    private CompanyService companyService;
    
    @Mock
    private PositionsSearchFactory positionsSearchFactory;
    
    @Mock
    private SupervisorAssigmentFactory supervisorAssigmentFactory;

    @Mock
    private Model model;

    @Mock
    private SecurityContext securityContext;
    
    @Mock
    private Authentication authentication;

    @InjectMocks
    private CompanyController companyController;

    private final String USERNAME = "company_user";
    private Company mockCompany;
    private MockedStatic<SecurityContextHolder> mockStaticSecurityContextHolder;


    @BeforeEach
    void setUp() {
        mockCompany = new Company(USERNAME);
        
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
    void testGetCompanyDashboard_ReturnsDashboardView() {
        String view = companyController.getCompanyDashboard();
        assertEquals("company/dashboard", view);
    }

    @Test
    void testRetrieveCompanyProfile_Success() {
        when(companyService.retrieveCompanyProfile(USERNAME)).thenReturn(mockCompany);
        
        String view = companyController.retrieveCompanyProfile(model);
        
        verify(model, times(1)).addAttribute("company", mockCompany);
        assertEquals("company/profile", view);
    }
    
    @Test
    void testSavePosition_CallsServiceAndRedirects() {
        TraineeshipPosition newPosition = new TraineeshipPosition();
        
        String view = companyController.savePosition(newPosition, model);
        
        verify(companyService, times(1)).savePosition(USERNAME, newPosition);
        assertEquals("company/dashboard", view);
    }
    
    @Test
    void testDeleteTraineeshipPosition_Success_Redirects() {
        doNothing().when(companyService).deleteTraineeshipPosition(USERNAME, 1);
        
        String view = companyController.deleteTraineeshipPosition(1, model);
        
        verify(companyService, times(1)).deleteTraineeshipPosition(USERNAME, 1);
        assertEquals("redirect:/company/list_available_positions", view);
    }
    
    @Test
    void testSubmitEvaluation_Success_RedirectsToAssignedList() {
        doNothing().when(companyService).submitEvaluation(USERNAME, 5, 5, 5, 5);

        String view = companyController.submitEvaluation(5, 5, 5, 5, model);

        verify(companyService, times(1)).submitEvaluation(USERNAME, 5, 5, 5, 5);
        assertEquals("redirect:/company/listOfAssignedPositions?success=true", view);
    }
}