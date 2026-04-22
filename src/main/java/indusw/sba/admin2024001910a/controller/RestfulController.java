package indusw.sba.admin2024001910a.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
public class RestfulController {
    @GetMapping("/members")
    public String gotMemberList() {
        return "<h1>Member List</h1>"; //MVC-view, Restful-response
    }
}
