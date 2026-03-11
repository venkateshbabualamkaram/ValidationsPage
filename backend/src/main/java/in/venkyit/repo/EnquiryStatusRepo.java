package in.venkyit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.venkyit.Entity.EnqiryStatus;

public interface EnquiryStatusRepo extends JpaRepository<EnqiryStatus,Integer>{

	@Query("select distinct(e.statusName) from EnqiryStatus e")
	public List<String> repfindByEnquiry();

}
