package GreetAPi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import GreetAPi.Client.WelcomeFeignClient;

@RestController
public class GreetRestController {
	
	@Autowired
	private WelcomeFeignClient welcomeFeignClient;
	
	@GetMapping("/greet")
	public String getGreetMessage()
	{
		String welcomemsg=welcomeFeignClient.getWelcomeMsg();
		String greetmsg="Good Morning,  ";
		
		return greetmsg +welcomemsg ;
	}

}
