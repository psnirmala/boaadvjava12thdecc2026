package com.boa.training.sampleapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class FirstController {
	
	@Autowired
	private Util util;
        
        @GetMapping("/welcome")
        @ResponseBody
        public String message() {
                String msg= "<html><body><h2>Welcome to Spring Boot";
                msg+=util.getMessage();
                msg+="</h2></body></html>";
                return msg;
        }

}