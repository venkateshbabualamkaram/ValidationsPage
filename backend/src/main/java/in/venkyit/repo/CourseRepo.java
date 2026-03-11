package in.venkyit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.venkyit.Entity.Courses;
import in.venkyit.utils.Course;

public interface CourseRepo extends JpaRepository<Courses,Integer>{

	@Query("select distinct(c.courseName) from Courses c")
	public List<String> getAllCourses();


}
