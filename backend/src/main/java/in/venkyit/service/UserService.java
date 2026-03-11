package in.venkyit.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import in.venkyit.Entity.User_Dtls;
import in.venkyit.bind.FormDto;
import in.venkyit.bind.LoginDto;
import in.venkyit.bind.Unlock;


public interface UserService {
	
	
	public boolean Signup(FormDto form);
	
	public boolean unlock(Unlock unlock);

	public User_Dtls login(LoginDto login);

	public boolean forgot(String email);
}
