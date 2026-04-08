package mks.myworkspace.crm.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
/**
 * HomeController handles the home page of the CRM system.
 * @author johanna nguyen
 * @version 0.0.1
 */

@Controller
public class HomeController {
	/**
	 * displayMessage is a method used to present default message
	 * @return message
	 */
	@RequestMapping("/")
    public ModelAndView displayMessage() {

        ModelAndView mv = new ModelAndView();

        mv.addObject("message", "Welcome to MyCRM!");
        mv.setViewName("home");

        return mv;
    }

    
}
