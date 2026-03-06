package in.venkyit.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;


@Component
public class EmailUtils{
	
	@Autowired
	private JavaMailSender mailSender;
		
	
	public boolean SentMail(String to,String subject,String body) {
		
		MimeMessage mimeMsg=mailSender.createMimeMessage();		
		try {
			MimeMessageHelper helper=new MimeMessageHelper(mimeMsg,true);
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(body,true);
			mailSender.send(mimeMsg);
			return true;
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
}
