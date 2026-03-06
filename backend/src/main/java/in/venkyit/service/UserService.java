package in.venkyit.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import in.venkyit.bind.FormDto;
import in.venkyit.bind.LoginDto;
import in.venkyit.bind.Unlock;


public interface UserService {
	
	
	public boolean Signup(FormDto form);
	
	public boolean unlock(Unlock unlock);

	public boolean login(LoginDto login);

	public boolean forgot(String email);
}
