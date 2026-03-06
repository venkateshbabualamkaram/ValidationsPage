package in.venkyit.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Component;

@Component
public class PwdUtils {
	
	
	public String generatePwd(int length) {
		
        String letters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String symbols = "!@#$%^&*()-_=+[]{}|;:,.<>?";
        
        // Combine all characters
        String combinedChars = letters + numbers + symbols;
        
        String generated=RandomStringUtils.random(length, combinedChars);
        
        return generated;
	}
}
