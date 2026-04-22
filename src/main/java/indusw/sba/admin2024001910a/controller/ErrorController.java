package indusw.sba.admin2024001910a.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/errors")
public class ErrorController {
    @GetMapping("/404")
    public String get404() {
        return "../errors/404"; // view : /errors/404.html 지정
    }
}
