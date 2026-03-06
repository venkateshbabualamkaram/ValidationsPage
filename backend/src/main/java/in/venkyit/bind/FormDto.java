package in.venkyit.bind;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class FormDto {
	
	private String name;
	
	private String email;
	
	private String phno;
	
	private String pwd;
	
	private String accStatus;
}
