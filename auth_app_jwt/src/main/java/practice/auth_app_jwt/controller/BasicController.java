package practice.auth_app_jwt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicController {

    @GetMapping("/")
    public String index() {

        return "index ok";
    }

    @GetMapping("/page")
    public String page() {

        return "page ok";
    }

    @GetMapping("/admin-page")
    public String adminPage() {

        return "adminPage ok";
    }
}
