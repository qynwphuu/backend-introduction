package fi.haagahelia.backend.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


// WE NEED TO ANNOTATE THE CONTROLLER WITH @CONTROLLER SO THAT IT
// UNDERTSTANDS TO REPLY WHEN USER GOES WITH BROWSER TO HTTP://LOCALHOST:8080
// EVERY CONTROLLER HAS AT LEATS THREE OPTIONS WHAT IT CAN SPIT OUT
// 1) HARD CODED STRING TO BROWSER 2) CONTENTS OF .HTML FILE 3) JSON
// FOR SIMPLE START WE PICK NUMEBR 1 WHICH REQUIRES @RESPONSEBODY ANNOTATIO  


@Controller
@ResponseBody
public class HelloController {
    // INSIDE CONTROLLER YOU IN MOST CASES NEED METHOD THAT RESPONSES
    // IN SPECIFIC ENDPOINT THAT IS DONE USING REQUESTMAPPING


    @RequestMapping("/index")
    public String printToScreenMainPage() {
        return "This is the main page";
    }

    @RequestMapping("/contact")
    public String printToScreenContactPage() {
        return "This is the contact page";
    }
    
    @RequestMapping("/hello")
    public String printToScreenTheMoonJohn(
            @RequestParam String location,
            @RequestParam String name) {

        return "Welcome to the " + location + " " + name + "!"; 
    }
    
}
