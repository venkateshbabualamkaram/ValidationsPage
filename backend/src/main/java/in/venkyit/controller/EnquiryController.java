package in.venkyit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.venkyit.Entity.StudentEnquires;
import in.venkyit.bind.DashBoardDto;
import in.venkyit.bind.EnquiryDto;
import in.venkyit.service.EnquiryService;
import in.venkyit.service.UserService;
import in.venkyit.utils.Course;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
public class EnquiryController {
	
	@Autowired
	private HttpSession session;
	
	@Autowired
	private Course course;
	
	@Autowired
	private EnquiryService service;
	
	@GetMapping("/dashboard")
	public ResponseEntity<?> getDashboard(HttpServletRequest request){
		
		System.out.println("Requested session Id:"+request.getRequestedSessionId());
		
		
		System.out.println("Requested session id: " + request.getRequestedSessionId());
		HttpSession session = request.getSession(false);
		System.out.println("Session object: " + session);

	    	   
	    if(session == null){
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body("Session expired");
	    }
	    Integer userId = (Integer) session.getAttribute("userId");
	    System.out.println(userId);

	    if(userId == null){
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body("User not logged in");
	    }

	    DashBoardDto dashboard = service.dashboard(userId);

	    return ResponseEntity.ok(dashboard);
	}
	@PostMapping("/addEnquiry")
	public ResponseEntity<String> addEnquiry(@RequestBody EnquiryDto enquiry){
		
		boolean status=service.addEnquiry(enquiry);
		
		if(status) {
			return new ResponseEntity<>("enquiry added into the database",HttpStatus.OK);
		}
		return new ResponseEntity<>("enquiry is not added here",HttpStatus.BAD_REQUEST);
	}
	
	
	@GetMapping("/courses")
	public ResponseEntity<List<String>> getCourse(){
		
		List<String> courses=service.getCourse();
		
		if(course!=null) {
			return new ResponseEntity<>(courses,HttpStatus.OK);
		}
		return null;
	}
	
	@GetMapping("/enquires")
	public ResponseEntity<List<String>> getEnquires(){
		List<String> enquires=service.getEnquires();
		
		if(enquires!=null) {
			return new ResponseEntity<>(enquires,HttpStatus.OK);
		}
		return null;
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<StudentEnquires>> viewEnquires(@PathVariable Integer userId){
		
		System.out.println("userFound:"+userId);
		
		List<StudentEnquires> AllEnquires=service.getAllStudentEnquires(userId);
		
		System.out.println("records found"+AllEnquires.size());
		
		if(AllEnquires!=null) {
			return new ResponseEntity<>(AllEnquires,HttpStatus.OK);
		}
		return null;
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteStudentWithId(@PathVariable Integer id){
		
		boolean status=service.deleteStudentWithId(id);
		
		if(status) {
			return new ResponseEntity<>("delete student successfully",HttpStatus.OK);
		}
		return new ResponseEntity<>("there is an error occurs",HttpStatus.BAD_REQUEST);
	}
}
