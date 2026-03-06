package in.venkyit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.venkyit.Entity.Courses;

public interface CourseRepo extends JpaRepository<Courses,Integer>{

}
