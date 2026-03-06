package in.venkyit.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="AIT_ENQUIRY_STATUS")
@Data
public class EnqiryStatus {
	
	@Column(name="STATUS_ID")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Id
	private Integer statusId;
	
	@Column(name="STATUS_NAME")
	private String statusName;
}
