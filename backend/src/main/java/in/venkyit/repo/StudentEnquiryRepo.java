package in.venkyit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.venkyit.Entity.StudentEnquires;

public interface StudentEnquiryRepo extends JpaRepository<StudentEnquires,Integer>{

}
