package mks.myworkspace.crm.test;

import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.ModelAndView;

import mks.myworkspace.crm.controller.HomeController;

import static org.junit.jupiter.api.Assertions.*;
/**
 * HomeControllerTest is class used to test home controller
 * @author johanna nguyen
 * version 0.0.1
 */

public class HomeControllerTest {
	/**
	 * testHome is a method used to test presentation of default message
	 */

    @Test
    public void testHome() {

        HomeController controller = new HomeController();

        ModelAndView mv = controller.displayMessage();

        assertEquals("home", mv.getViewName());
    }
}