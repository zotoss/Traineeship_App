package myy803.traineeship_app.controllers;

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

import myy803.traineeship_app.domain.Company;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.searchstrategies.PositionsSearchFactory;
import myy803.traineeship_app.services.CompanyService;
import myy803.traineeship_app.supervisorsearchstrategies.SupervisorAssigmentFactory; 

@Controller
public class CompanyController {
	
	@Autowired
	public PositionsSearchFactory positionsSearchFactory;
	@Autowired
	public SupervisorAssigmentFactory supervisorAssigmentFactory;
	

	@Autowired
	public CompanyService companyService; 
    

	
	@RequestMapping("/company/dashboard")
    public String getCompanyDashboard(){
       
    	return "company/dashboard";
    }
    
    @RequestMapping("/company/profile")
    public String retrieveCompanyProfile(Model model){
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();	
    	String username = authentication.getName();
    	Company company = companyService.retrieveCompanyProfile(username);
    	
    	model.addAttribute("company", company);
    	
    	return "company/profile";
    }
    
    @RequestMapping("/company/save_profile")
    public String saveProfile(@ModelAttribute("company") Company company, Model theModel) {
    	companyService.saveProfile(company);

    	return "company/dashboard";
    }
    
    @RequestMapping("/company/list_available_positions")
    public String listAvailablePositions(Model model){
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();	
    	String username = authentication.getName();
    	List<TraineeshipPosition> positions = companyService.getAvailablePositions(username);

    	model.addAttribute("positions", positions);
    	
    	return "company/available_positions";
    }

    @RequestMapping("/company/show_position_form")
    public String showPositionForm(Model model) {
    	TraineeshipPosition position = new TraineeshipPosition();  
    	model.addAttribute("position", position);
	    return "company/position";
    }
    
    @RequestMapping("/company/save_position")
    public String savePosition(@ModelAttribute("position") TraineeshipPosition position, Model model) {
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();	
    	String username = authentication.getName();
    	companyService.savePosition(username, position);

    	return "company/dashboard";
    }
    
    
    @RequestMapping("/company/listOfAssignedPositions")
	public String listPositionsAssignedToStudents(Model model) {
		String companyUsername = SecurityContextHolder.getContext().getAuthentication().getName(); 
		List<TraineeshipPosition> assignedPositions = companyService.retrieveAssignedPositions(companyUsername);
		model.addAttribute("assignedPositions", assignedPositions);
		return "company/listOfAssignedPositions";
	}
    
    
    @PostMapping("/company/list_available_positions") 
    public String deleteTraineeshipPosition(@RequestParam("id") int positionId, Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();      
        try {
            companyService.deleteTraineeshipPosition(username, positionId);
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "redirect:/company/list_available_positions?error=true"; 
        }
        
        return "redirect:/company/list_available_positions";
    }
    
    @GetMapping("/company/show_evaluation_form")
    public String showEvaluationForm(@RequestParam("positionId") int positionId, Model model) {
        model.addAttribute("positionId", positionId);
        
        return "company/evaluation_form"; 
    }


    @PostMapping("/company/submit_evaluation")
    public String submitEvaluation(
            @RequestParam("positionId") int positionId,
            @RequestParam("motivation") int motivation,
            @RequestParam("effectiveness") int effectiveness,
            @RequestParam("efficiency") int efficiency,
            Model model) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        
        try {
            companyService.submitEvaluation(username, positionId, motivation, effectiveness, efficiency);
            
        } catch (RuntimeException e) {
         
            model.addAttribute("errorMessage", e.getMessage());
            return "redirect:/company/listOfAssignedPositions?error=true"; 
        }
        
        return "redirect:/company/listOfAssignedPositions?success=true";
    }

}