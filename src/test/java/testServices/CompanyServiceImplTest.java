package testServices;

import myy803.traineeship_app.domain.Company;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.domain.Evaluation;
import myy803.traineeship_app.domain.EvaluationType;
import myy803.traineeship_app.mappers.CompanyMapper;
import myy803.traineeship_app.mappers.TraineeshipPositionsMapper;
import myy803.traineeship_app.services.CompanyService;
import myy803.traineeship_app.services.CompanyServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompanyServiceImplTest {

    @Mock
    private CompanyMapper companyMapper;

    @Mock
    private TraineeshipPositionsMapper positionsMapper;

    @InjectMocks
    private CompanyServiceImpl companyService;

    private Company mockCompany;
    private TraineeshipPosition mockPosition;

    @BeforeEach
    void setUp() {
        mockCompany = new Company("company_user");
        mockCompany.setCompanyName("Tech Solutions");
        mockCompany.setPositions(new ArrayList<>());
        
        mockPosition = new TraineeshipPosition();
        mockPosition.setId(20);
        mockPosition.setCompany(mockCompany);
        mockPosition.setIsAvailable(true);
    }


    @Test
    void testSavePosition_Success() {

        when(companyMapper.findByUsername("company_user")).thenReturn(mockCompany);


        companyService.savePosition("company_user", mockPosition);

        assertEquals(mockCompany, mockPosition.getCompany());
        assertTrue(mockCompany.getPositions().contains(mockPosition));
        verify(positionsMapper, times(1)).save(mockPosition);
    }
    

    @Test
    void testDeleteTraineeshipPosition_MarksAsUnavailable() {

        when(companyMapper.findByUsername("company_user")).thenReturn(mockCompany);
        when(positionsMapper.findById(20)).thenReturn(Optional.of(mockPosition));

        companyService.deleteTraineeshipPosition("company_user", 20);

        assertFalse(mockPosition.getIsAvailable());
        verify(positionsMapper, times(1)).save(mockPosition);
    }


    @Test
    void testSubmitEvaluation_Success() {

        when(companyMapper.findByUsername("company_user")).thenReturn(mockCompany);
        when(positionsMapper.findById(20)).thenReturn(Optional.of(mockPosition));


        companyService.submitEvaluation("company_user", 20, 5, 4, 3);

        verify(positionsMapper, times(1)).save(mockPosition);
        assertEquals(1, mockPosition.getEvaluations().size());
        Evaluation evaluation = mockPosition.getEvaluations().get(0);
        assertEquals(EvaluationType.COMPANY_EVALUATION, evaluation.getEvaluationType());
        assertEquals(5, evaluation.getMotivation());
    }
}