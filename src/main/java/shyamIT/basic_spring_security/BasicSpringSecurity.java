package shyamIT.basic_spring_security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicSpringSecurity {

    @GetMapping("/greet")
    public String greet(){
        return "Hello";
    }

    @GetMapping("contact")
    public String contact(){
        return "Mobile Number: 9912694164";
    }
}
