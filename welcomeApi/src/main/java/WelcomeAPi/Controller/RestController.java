package WelcomeAPi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController {

	@Autowired
	private Environment environment;
	
	@GetMapping("/welcome")
	public String welCome()
	{
	String property=	environment.getProperty("server.port");
		String msg="Welcome to Rest API   "+property;
		return msg;
	}
}
