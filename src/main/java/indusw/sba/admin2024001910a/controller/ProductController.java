package indusw.sba.admin2024001910a.controller;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Component
@RequestMapping("/products")
public class ProductController {
    @GetMapping("/list")
    public String getProducts() { // url : localhost:8000/products/list
        return "../products/list";

    }

    @GetMapping("/cards") // 최상위 디렉토리
    public String goCards(){
        return "../products/cards";
        // ./cards 를 지정하면 현재가 /products/ 이므로 접근 가능
    }
}
