package org.example.authority;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @PostMapping("/public")
    public String postPublic() {
        return "Access to 'POST /public'";
    }

    @GetMapping("/public")
    public String getPublic() {
        return "Access to 'GET /public'";
    }

    @GetMapping("/secured")
    public String secured() {
        return "Access to '/secured'";
    }

    @GetMapping("/user")
    public String user() {
        return "Access to '/user'";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Access to '/admin'";
    }

}
