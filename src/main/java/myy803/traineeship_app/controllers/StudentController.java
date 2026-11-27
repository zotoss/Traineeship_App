package myy803.traineeship_app.controllers;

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

import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.services.StudentService; 

@Controller
public class StudentController {
	@Autowired 
	StudentService studentService;
	
	
	@RequestMapping("/student/dashboard")
    public String getStudentDashboard(){
       
    	return "student/dashboard";
    }
    
    @RequestMapping("/student/profile")
    public String retrieveStudentProfile(Model model){
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();	
    	String studentUsername = authentication.getName();
    	System.err.println("Logged use: " + studentUsername);
    	

    	Student student = studentService.retrieveStudentProfile(studentUsername);
		
    	model.addAttribute("student", student);
       	
    	return "student/profile";
    }
    
    @RequestMapping("/student/save_profile")
    public String saveProfile(@ModelAttribute("student") Student student, Model theModel) {
    	studentService.saveProfile(student);
		
    	return "student/dashboard";
    }
    
    
    @GetMapping("/student/logbookReport")
	public String viewLogbook(Model model) {
		String studentUsername = SecurityContextHolder.getContext().getAuthentication().getName(); 
		Student student = studentService.retrieveStudentProfile(studentUsername);
		TraineeshipPosition position = student.getAssignedTraineeship();
		int id = position.getId();
		String logbook = studentService.getLogbook(id);
	    if (logbook == null || logbook.trim().isEmpty()) {
	        logbook = "No entries yet...";
	    }
	    model.addAttribute("position", position);
	    model.addAttribute("logbook", logbook);
	    model.addAttribute("id", id);
	    
	    return "student/logbookReport";
	}

	@PostMapping("/student/logbookReport")
	public String addLogbookEntry(@RequestParam("id") int id, @RequestParam("entry") String entry) {
		String studentUsername = SecurityContextHolder.getContext().getAuthentication().getName(); 
	    studentService.addLogbookEntry(studentUsername, id, entry);
	    return "redirect:/student/logbookReport?id=" + id;
	}
}