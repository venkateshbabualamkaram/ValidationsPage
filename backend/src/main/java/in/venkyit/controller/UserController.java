package in.venkyit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.venkyit.bind.ForgotDto;
import in.venkyit.bind.FormDto;
import in.venkyit.bind.LoginDto;
import in.venkyit.bind.Unlock;
import in.venkyit.service.UserService;

@RestController
@CrossOrigin(origins="http://localhost:3000")
public class UserController {
	
	@Autowired
	private UserService service;
	
	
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
	public ResponseEntity<String> login(@RequestBody LoginDto login){
		
		boolean status=service.login(login);
		
		if(status) {
			return new ResponseEntity<>("login successful",HttpStatus.OK);
		}else {
			return new ResponseEntity<>("invalid credentials",HttpStatus.BAD_GATEWAY);
		}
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
}
