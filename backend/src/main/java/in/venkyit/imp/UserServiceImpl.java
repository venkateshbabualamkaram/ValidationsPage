package in.venkyit.imp;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import in.venkyit.Entity.User_Dtls;
import in.venkyit.bind.FormDto;
import in.venkyit.bind.LoginDto;
import in.venkyit.bind.Unlock;
import in.venkyit.repo.UserdtlsRepo;
import in.venkyit.service.UserService;
import in.venkyit.utils.EmailUtils;
import in.venkyit.utils.PwdUtils;
import jakarta.servlet.http.HttpSession;

@Component
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserdtlsRepo repo;
	
	@Autowired
	private PwdUtils pwd;
	
	@Autowired
	private EmailUtils emailUtils;
	
	@Autowired
	private HttpSession session;

	@Override
	public boolean Signup(FormDto form) {
		
		//TODO Auto-generated password generator
		String password=pwd.generatePwd(7);
		
		User_Dtls email=repo.findByEmail(form.getEmail());
		System.out.println(email);
		
		
		
		// TODO Auto-generated method stub
		User_Dtls user=new User_Dtls();
		

		
		user.setName(form.getName());
		user.setEmail(form.getEmail());
		user.setPhno(form.getPhno());
		user.setPwd(password);
		user.setAccStatus("Locked");
		
		
		
		if(email!=null){
			return false;
		}
		
		repo.save(user);
		try {
			String mail=form.getEmail();
			String body= "<h3>your account is created</h3>"
					+"<p>please follow up the given link and create the password</p>"+password
					+"<a href=\"http://localhost:3000/unlock\">click here happy hacking</a>";
			emailUtils.SentMail(mail,"unlock your account",body);
		}catch(Exception e) {
			e.printStackTrace();
		}

		return true;
	}

	@Override
	public boolean unlock(Unlock unlock) {
		
		//TODO we need to check the temporary password existing or not
		User_Dtls user=repo.findByPwd(unlock.getTemporaryPassword());
		if(user!=null) {
			if(unlock.getNewPassword().equals(unlock.getConfirmPassword())) {
				user.setPwd(unlock.getNewPassword());
				user.setAccStatus("unlock");
				repo.save(user);
			}
			return true;
		}
		return false;
	}

	@Override
	public User_Dtls login(LoginDto login) {
		// TODO Auto-generated method stub
		User_Dtls user=repo.findByNameAndPwd(login.getName(),login.getPassword());
		
		System.out.println("user form db:"+user);
		
		if(user!=null) {
			 session.setAttribute("userId", user.getUserId());
			 
			 Object entity=session.getAttribute("userId");
			 
			 System.out.println("Login session ID:"+session.getId());
			 
			 System.out.println(entity);
			 
			return user;
		}
		return null;
	}

	@Override
	public boolean forgot(String email) {
		// TODO Auto-generated method stub
		if(email!=null) {
			User_Dtls user=repo.findByEmail(email);
			String password=user.getPwd();
			
			String to=email;
			String subject="please change your password";
			String body="you have got one email with a password:"+password+"go with a given link"
					+"<a href=\"http://localhost:3000/unlock\" and change the password </a>";
			emailUtils.SentMail(to, subject, body);
			return true;
		}		
		return false;
	}
	
	
}
