package myy803.traineeship_app.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.searchstrategies.PositionsSearchFactory;
import myy803.traineeship_app.searchstrategies.PositionsSearchStrategy;
import myy803.traineeship_app.services.CommitteeService;
import myy803.traineeship_app.supervisorsearchstrategies.SupervisorAssigmentFactory;
import myy803.traineeship_app.supervisorsearchstrategies.SupervisorAssignmentStrategy;

@Controller
public class CommitteeController {
    

	@Autowired
	public PositionsSearchFactory positionsSearchFactory;
	@Autowired
	public SupervisorAssigmentFactory supervisorAssigmentFactory;
    @Autowired
    public CommitteeService committeeService;

	
	@RequestMapping("/committee/dashboard")
    public String getCommitteeDashboard(){
       
    	return "committee/dashboard";
    }
    
	@RequestMapping("/committee/list_traineeship_applications")
	public String listTraineeshipApplications(Model model) {
		List<Student> traineeshipApplications = committeeService.listTraineeshipApplications();
		model.addAttribute("traineeship_applications", traineeshipApplications);
		return "committee/traineeship_applications";
	}
	
	@RequestMapping("/committee/find_positions")
	public String findPositions(
			@RequestParam("selected_student_id") String studentUsername, 
			@RequestParam("strategy") String strategy, Model model) {			
		PositionsSearchStrategy searchStrategy = positionsSearchFactory.create(strategy);
		List<TraineeshipPosition> positions = searchStrategy.search(studentUsername);
		model.addAttribute("positions", positions);
		model.addAttribute("student_username", studentUsername);
		model.addAttribute("searchStrategies", Arrays.asList("location", "interests", "grade"));
		
		return "committee/available_positions";
	}
	
	@RequestMapping("/committee/assign_position")
	public String assignPosition(
			@RequestParam("selected_position_id") Integer positionId, 
			@RequestParam("applicant_username") String studentUsername, 
			Model model) {
		committeeService.assignPosition(positionId, studentUsername);
		model.addAttribute("position_id", positionId);
		
		return "committee/supervisor_assignment";
	}

	@RequestMapping("/committee/assign_supervisor")
	public String assignSupervisor(
			@RequestParam("selected_position_id") Integer positionId, 
			@RequestParam("strategy") String strategy, 
			Model model) {
		SupervisorAssignmentStrategy assignmentStrategy = supervisorAssigmentFactory.create(strategy);
		assignmentStrategy.assign(positionId);
		model.addAttribute("assignmentStrategies", Arrays.asList("load", "interests", "availability"));
		
    	return "committee/dashboard";
	}
}