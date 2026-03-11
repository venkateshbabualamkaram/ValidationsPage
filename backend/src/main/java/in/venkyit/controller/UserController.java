package in.venkyit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.venkyit.Entity.User_Dtls;
import in.venkyit.bind.ForgotDto;
import in.venkyit.bind.FormDto;
import in.venkyit.bind.LoginDto;
import in.venkyit.bind.Unlock;
import in.venkyit.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@CrossOrigin(origins="http://localhost:3000")
public class UserController {
	
	@Autowired
	private UserService service;
	
	@Autowired
	private HttpSession session;
	
	@PostMapping("/signup")
	public ResponseEntity<String> SignUp(@RequestBody FormDto form){
		boolean status=service.Signup(form);
		if(status) {
			return new ResponseEntity<String> ("account created sucessfully",HttpStatus.OK);
		}
		return new ResponseEntity<String> ("account is already existed",HttpStatus.BAD_REQUEST);
	}
	
	@PostMapping("/unlock")
	public ResponseEntity<String> unLock(@RequestBody Unlock unlock){
		
		boolean status=service.unlock(unlock);
		if(status) {
			return new ResponseEntity<String> ("new password created successfully",HttpStatus.OK);
		}
		return new ResponseEntity<String> ("password is not created",HttpStatus.BAD_REQUEST);
	}
	
	@PostMapping("/login")
	public ResponseEntity<User_Dtls> login(@RequestBody LoginDto login){

	    User_Dtls user = service.login(login);

	    if(user != null){
	        return ResponseEntity.ok(user);
	    }

	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}
	
	@PostMapping("/forgot")
	public ResponseEntity<String> forgot(@RequestBody ForgotDto dto){
		
		boolean status=service.forgot(dto.getEmail());
		
		if(status) {
			return new ResponseEntity<>("mail sent change your password",HttpStatus.OK);
		}else {
			return new ResponseEntity<>("mail is not end there is a problem here",HttpStatus.BAD_GATEWAY);
		}
	}
	
	@GetMapping("/logout")
	public ResponseEntity<?> logOut(HttpServletRequest request){
		
		HttpSession session=request.getSession(false);
		
		if(session!=null) {
			session.invalidate();
		}
		return ResponseEntity.ok("logout successfull");
	}
}
