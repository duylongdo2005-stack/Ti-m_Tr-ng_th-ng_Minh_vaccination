package nhom_8_CMP184.vaccination;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "He thong tiem chung dang hoat dong";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}