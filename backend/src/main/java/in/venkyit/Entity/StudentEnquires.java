package in.venkyit.Entity;

import java.time.LocalDate;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="AIT_STUDENT_ENQUIRES")
@Data
public class StudentEnquires {
	
	@Column(name="ENQUIRY_ID")
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer enquiry_Id;
	
	@Column(name="STUDENT_NAME")
	private String studentName;
	
	@Column(name="PHNO")
	private Integer phno;
	
	@Column(name="CLASS_MODE")
	private String classMode;
	
	@Column(name="COURSE_NAME")
	private String courseName;
	
	
	@Column(name="ENQUIRY_STATUS")
	private String enquiryStatus;
	
	@Column(name="CREATED_DATE")
	private LocalDate createdDate;
	
	@Column(name="UPDATED_DATE")
	private LocalDate updatedDate;
	
	@ManyToOne
	@JoinColumn(name="USER_ID",referencedColumnName="USER_ID")
	private User_Dtls user;
}
