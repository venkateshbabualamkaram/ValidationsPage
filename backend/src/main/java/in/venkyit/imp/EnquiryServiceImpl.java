package in.venkyit.imp;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.venkyit.Entity.StudentEnquires;
import in.venkyit.Entity.User_Dtls;
import in.venkyit.bind.DashBoardDto;
import in.venkyit.bind.EnquiryDto;
import in.venkyit.repo.CourseRepo;
import in.venkyit.repo.EnquiryStatusRepo;
import in.venkyit.repo.StudentEnquiryRepo;
import in.venkyit.repo.UserdtlsRepo;
import in.venkyit.service.EnquiryService;
import in.venkyit.utils.Course;
import jakarta.servlet.http.HttpSession;

@Service
public class EnquiryServiceImpl implements EnquiryService{
	
	@Autowired
	private StudentEnquiryRepo repo;
	
	@Autowired
	private CourseRepo rep;
	
	@Autowired
	private UserdtlsRepo userRepo;
	
	@Autowired
	private EnquiryStatusRepo reps;
	
	@Autowired
	private HttpSession session;

	@Override
	public DashBoardDto dashboard(Integer userId) {

	    DashBoardDto response = new DashBoardDto();

	    Optional<User_Dtls> findById = userRepo.findById(userId);

	    if(findById.isPresent()){

	        User_Dtls userEntity = findById.get();

	        List<StudentEnquires> enquires = userEntity.getEnquires();

	        Integer totalcnt = enquires.size();

	        Integer enrolledCnt = (int) enquires.stream()
	                .filter(e -> "enrolled".equals(e.getEnquiryStatus()))
	                .count();

	        Integer lostCnt = (int) enquires.stream()
	                .filter(e -> "not enrolled".equals(e.getEnquiryStatus()))
	                .count();

	        response.setTotalCount(totalcnt);
	        response.setEnrolled(enrolledCnt);
	        response.setLostCount(lostCnt);
	    }

	    return response;
	}
	@Override
	public boolean addEnquiry(EnquiryDto enquiry) {

	    StudentEnquires enquires;

	    if(enquiry.getEnquiry_Id() != null) {

	        // UPDATE CASE
	        enquires = repo.findById(enquiry.getEnquiry_Id()).orElse(new StudentEnquires());

	    } else {

	        // ADD CASE
	        enquires = new StudentEnquires();
	    }

	    enquires.setStudentName(enquiry.getStudentName());
	    enquires.setPhno(enquiry.getContactNumber());
	    enquires.setEnquiryStatus(enquiry.getEnquiryStatus());
	    enquires.setCourseName(enquiry.getCourse());
	    enquires.setClassMode(enquiry.getClassMode());
	    enquires.setUpdatedDate(enquiry.getUpdatedDate());
	    enquires.setCreatedDate(enquiry.getCreatedDate());

	    Integer userId = (Integer) session.getAttribute("userId");

	    User_Dtls user = userRepo.findById(userId).orElse(null);

	    enquires.setUser(user);

	    repo.save(enquires);

	    return true;
	}
	@Override
	public List<String> getCourse() {
		// TODO Auto-generated method stub
		List<String> courses=rep.getAllCourses();
		return courses;
	}

	@Override
	public List<String> getEnquires() {
		// TODO Auto-generated method stub
		List<String> enquires=reps.repfindByEnquiry();
		return enquires;
	}

	@Override
	public List getAllStudentEnquires(Integer userId) {
		// TODO Auto-generated method stub
		List<StudentEnquires> AllEnquires=repo.findByUserUserId(userId);
		return AllEnquires;
	}
	@Override
	public boolean deleteStudentWithId(Integer id) {
		// TODO Auto-generated method stub
		if(id!=null) {
			repo.deleteById(id);
			return true;
		}
		return false;
	}
}
