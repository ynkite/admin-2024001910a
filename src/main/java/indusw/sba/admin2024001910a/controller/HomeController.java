package indusw.sba.admin2024001910a.controller;

import jakarta.annotation.Nullable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    @GetMapping("/") // 최상위 디렉토리
//@RequestMapping(value="/", method={RequestMethod.GET}) = @GetMapping("/") 이게 더 편하기 때문에 지금은 이 코드를 쓴다
    public String goHome() {
        return "redirect:/main/index"; // .html 접미사 (suffix) 를 자동 추가, index.html에서는 attrname으로 접근
    }

    @GetMapping("/main/index") // 최상위 디렉토리
    public String goIndex(@Nullable @RequestParam("p") String p, Model model ) {
        model.addAttribute("attrname", p); // ?p=*** -> ?p=attrname
        //index.html에 attrname 이름으로 p String 객체 값을 model 객체에 저장
        return "./main/index"; // .html 접미사 (suffix) 를 자동 추가, index.html에서는 attrname으로 접근
    }

}
