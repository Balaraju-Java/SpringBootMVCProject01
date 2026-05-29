package com.bala.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ShowingHomeController {
	@RequestMapping("/home")
	public String DisplayShowHome() {
		return "welcome";
	}

}
