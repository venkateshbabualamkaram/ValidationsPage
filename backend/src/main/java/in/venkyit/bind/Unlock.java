package in.venkyit.bind;

import lombok.Data;

@Data
public class Unlock {

	private String temporaryPassword;
	
	private String newPassword;
	
	private String confirmPassword;
}
