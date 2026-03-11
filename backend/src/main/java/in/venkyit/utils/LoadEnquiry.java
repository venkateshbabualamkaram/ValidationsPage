package in.venkyit.utils;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import in.venkyit.Entity.EnqiryStatus;
import in.venkyit.repo.EnquiryStatusRepo;

@Component
public class LoadEnquiry implements ApplicationRunner{
	
	@Autowired
	private EnquiryStatusRepo repo;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		
		repo.deleteAll();
		
		EnqiryStatus e1=new EnqiryStatus();
		e1.setStatusName("enrolled");
		
		EnqiryStatus e2=new EnqiryStatus();
		e2.setStatusName("not enrolled");
		
		List<EnqiryStatus> enquires=Arrays.asList(e1,e2);
		repo.saveAll(enquires);
		
	}
	
	
	
}
