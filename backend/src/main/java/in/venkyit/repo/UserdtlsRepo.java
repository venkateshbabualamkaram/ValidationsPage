package in.venkyit.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.data.repository.query.Param;

import in.venkyit.Entity.User_Dtls;

public interface UserdtlsRepo extends JpaRepository<User_Dtls,Integer>{

	
	public User_Dtls findByEmail(String email);
	
	public User_Dtls findByPwd(String pwd);
	
	public User_Dtls findByNameAndPwd(String name,String pwd);
}
