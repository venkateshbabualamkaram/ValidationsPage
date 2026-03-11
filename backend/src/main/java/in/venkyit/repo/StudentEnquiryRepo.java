package in.venkyit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.venkyit.Entity.StudentEnquires;

public interface StudentEnquiryRepo extends JpaRepository<StudentEnquires,Integer>{

	public List<StudentEnquires> findByUserUserId(Integer userId);

}
