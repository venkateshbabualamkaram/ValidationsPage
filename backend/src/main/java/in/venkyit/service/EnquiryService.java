package in.venkyit.service;

import java.util.List;

import in.venkyit.Entity.StudentEnquires;
import in.venkyit.bind.DashBoardDto;
import in.venkyit.bind.EnquiryDto;
import in.venkyit.utils.Course;

public interface EnquiryService {

	public DashBoardDto dashboard(Integer userId);

	public boolean addEnquiry(EnquiryDto enquiry);

	public List<String> getCourse();

	public List<String> getEnquires();

	public List<StudentEnquires> getAllStudentEnquires(Integer userId);

	public boolean deleteStudentWithId(Integer id); 

}
