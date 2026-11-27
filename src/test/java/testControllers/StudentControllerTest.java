package testControllers;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import myy803.traineeship_app.controllers.StudentController;
import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.services.StudentService;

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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @Mock
    private Model model;

    @Mock
    private SecurityContext securityContext;
    
    @Mock
    private Authentication authentication;

    @InjectMocks
    private StudentController studentController;

    private final String USERNAME = "test_student";
    private Student mockStudent;
    private TraineeshipPosition mockPosition;
    
    private MockedStatic<SecurityContextHolder> mockStaticSecurityContextHolder;

    @BeforeEach
    void setUp() {
        mockStudent = new Student(USERNAME);
        
        mockPosition = new TraineeshipPosition();
        mockPosition.setId(10);
        mockPosition.setStudentLogbook("Log entry 1");
        mockStudent.setAssignedTraineeship(mockPosition);
        
        // Setup mock for SecurityContextHolder (static mock)
        mockStaticSecurityContextHolder = Mockito.mockStatic(SecurityContextHolder.class);
        mockStaticSecurityContextHolder.when(SecurityContextHolder::getContext).thenReturn(securityContext);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn(USERNAME);
    }
    
    @AfterEach
    void tearDown() {
        // Close the static mock after each test
        mockStaticSecurityContextHolder.close();
    }


    @Test
    void testGetStudentDashboard_ReturnsDashboardView() {
        String view = studentController.getStudentDashboard();
        assertEquals("student/dashboard", view);
    }

    @Test
    void testRetrieveStudentProfile_AddsStudentToModelAndReturnsProfileView() {
        when(studentService.retrieveStudentProfile(USERNAME)).thenReturn(mockStudent);
        
        String view = studentController.retrieveStudentProfile(model);
        
        verify(model, times(1)).addAttribute("student", mockStudent);
        assertEquals("student/profile", view);
    }

    @Test
    void testSaveProfile_CallsServiceAndRedirectsToDashboard() {
        String view = studentController.saveProfile(mockStudent, model);
        
        verify(studentService, times(1)).saveProfile(mockStudent);
        assertEquals("student/dashboard", view);
    }
    
    @Test
    void testViewLogbook_Success_ReturnsLogbookReportView() {
        when(studentService.retrieveStudentProfile(USERNAME)).thenReturn(mockStudent);
        when(studentService.getLogbook(10)).thenReturn("Log entry 1");

        String view = studentController.viewLogbook(model);
        
        verify(model, times(1)).addAttribute("logbook", "Log entry 1");
        assertEquals("student/logbookReport", view);
    }
    
    @Test
    void testAddLogbookEntry_CallsServiceAndRedirectsToReport() {
        String entry = "New entry";
        
        String view = studentController.addLogbookEntry(10, entry);
        
        verify(studentService, times(1)).addLogbookEntry(USERNAME, 10, entry);
        assertEquals("redirect:/student/logbookReport?id=10", view);
    }
}