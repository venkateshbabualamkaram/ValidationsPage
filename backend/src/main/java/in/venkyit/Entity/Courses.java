package in.venkyit.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="AIT_Courses")
@Data
public class Courses {
	
	
	@Id
	@Column(name="COURSE_ID")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer courseId;
	
	@Column(name="COURSE_NAME")
	private String courseName;
}
