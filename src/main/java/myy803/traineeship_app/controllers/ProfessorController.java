package myy803.traineeship_app.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.traineeship_app.domain.Professor;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.services.ProfessorService; 

@Controller
public class ProfessorController {
	

	
	@Autowired 
	ProfessorService professorService;
	
	 @RequestMapping("/professor/dashboard")
    public String getProfessorDashboard(){
       
    	return "professor/dashboard";
    }
    
    @RequestMapping("/professor/profile")
    public String retrieveProfessorProfile(Model model){
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();	
    	String username = authentication.getName();
    	System.err.println("Logged use: " + username);
    	    	
  
    	Professor professor = professorService.retrieveProfessorProfile(username);
		
    
    	model.addAttribute("professor", professor);
    	
    	return "professor/profile";
    }
    
    @RequestMapping("/professor/save_profile")
    public String saveProfile(@ModelAttribute("profile") Professor professor, Model theModel) {
    	professorService.saveProfile(professor);
    	
    	return "professor/dashboard";
    }
    
    @GetMapping("/professor/superviseList")
	public String superviseList(Model model) {
		String professorUsername = SecurityContextHolder.getContext().getAuthentication().getName(); 
		List<TraineeshipPosition> supervisedPositions = professorService.superviseList(professorUsername);
		if (supervisedPositions == null) {
	        supervisedPositions = new ArrayList<>();
	    }
		model.addAttribute("supervisedPositions", supervisedPositions);
		return "professor/superviseList";
	}
    
    
    @GetMapping("/professor/show_evaluation_form")
    public String showEvaluationForm(@RequestParam("positionId") int positionId, Model model) {
        model.addAttribute("positionId", positionId);
        
        return "professor/professor_evaluation_form"; 
    }


    @PostMapping("/professor/submit_evaluation")
    public String submitEvaluation(
            @RequestParam("positionId") int positionId,
            @RequestParam("motivation") int motivation,
            @RequestParam("effectiveness") int effectiveness,
            @RequestParam("efficiency") int efficiency,
            @RequestParam("facilities") int facilities,
            @RequestParam("guidance") int guidance,
            Model model) {
        
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        
        try {
            professorService.submitProfessorEvaluation(
                username, positionId, motivation, effectiveness, efficiency, facilities, guidance
            );
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());

            return "redirect:/professor/dashboard?error=true"; 
        }

        return "redirect:/professor/dashboard?success=true";
    }
}