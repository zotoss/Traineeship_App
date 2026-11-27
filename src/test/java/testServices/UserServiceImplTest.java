package testServices;


import myy803.traineeship_app.domain.*;
import myy803.traineeship_app.mappers.*;
import myy803.traineeship_app.services.UserServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Mock
    private UserMapper userMapper;

    @Mock
    private StudentMapper studentMapper;

    @Mock
    private ProfessorMapper professorMapper;

    @Mock
    private CompanyMapper companyMapper;
    
    @InjectMocks
    private UserServiceImpl userService;

    private User newUser;

    @BeforeEach
    void setUp() {
        newUser = new User();
        newUser.setUsername("testuser");
        newUser.setPassword("rawpassword");
    }

    @Test
    void testSaveUser_StudentRole_Success() {
  
        newUser.setRole(Role.STUDENT);
        when(bCryptPasswordEncoder.encode("rawpassword")).thenReturn("encodedpassword");


        userService.saveUser(newUser);


        assertEquals("encodedpassword", newUser.getPassword());
        verify(userMapper, times(1)).save(newUser);

        verify(studentMapper, times(1)).save(any(Student.class));
        verify(professorMapper, never()).save(any(Professor.class));
        verify(companyMapper, never()).save(any(Company.class));
    }
    

    @Test
    void testIsUserPresent_Exists() {

        when(userMapper.findByUsername("testuser")).thenReturn(newUser);

  
        boolean isPresent = userService.isUserPresent(newUser);


        assertTrue(isPresent);
    }
}