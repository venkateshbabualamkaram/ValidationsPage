package in.venkyit.utils;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import in.venkyit.Entity.Courses;
import in.venkyit.repo.CourseRepo;

@Component
public class Course implements ApplicationRunner{
	
	@Autowired
	private CourseRepo repo;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		
		repo.deleteAll();
		
		Courses c1=new Courses();
		c1.setCourseName("java");
		
		Courses c2=new Courses();
		c2.setCourseName("python");
		
		Courses c3=new Courses();
		c3.setCourseName("machine Learning");
		
		Courses c4=new Courses();
		c4.setCourseName("Artificial intelligence");
		
		List<Courses> courses=Arrays.asList(c1,c2,c3,c4);
		
		repo.saveAll(courses);
		
	}

}
