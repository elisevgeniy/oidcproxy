package piece.of.cake.oidcproxy

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class MainController {

    @GetMapping("/")
    fun getMain(): String {
        return "Ok"
    }

}