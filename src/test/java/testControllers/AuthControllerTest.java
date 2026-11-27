package testControllers;


import myy803.traineeship_app.controllers.AuthController;
import myy803.traineeship_app.domain.User;
import myy803.traineeship_app.services.UserService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private Model model;

    @InjectMocks
    private AuthController authController;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setUsername("testuser");
    }

    @Test
    void testLogin_ReturnsLoginView() {
        String view = authController.login();
        assertEquals("auth/login", view);
    }

    @Test
    void testRegister_AddsUserToModelAndReturnsRegisterView() {
        String view = authController.register(model);
        
        verify(model, times(1)).addAttribute(eq("user"), any(User.class));
        assertEquals("auth/register", view);
    }

    @Test
    void testRegisterUser_UserNotPresent_SavesUserAndRedirectsToLogin() {
        when(userService.isUserPresent(testUser)).thenReturn(false);
        
        String view = authController.registerUser(testUser, model);
        
        verify(userService, times(1)).saveUser(testUser);
        verify(model, times(1)).addAttribute("successMessage", "User registered successfully!");
        assertEquals("auth/login", view);
    }

    @Test
    void testRegisterUser_UserIsPresent_DoesNotSaveUserAndRedirectsToLogin() {
        when(userService.isUserPresent(testUser)).thenReturn(true);
        
        String view = authController.registerUser(testUser, model);
        
        verify(userService, never()).saveUser(testUser);
        verify(model, times(1)).addAttribute("successMessage", "User already registered!");
        assertEquals("auth/login", view);
    }
}