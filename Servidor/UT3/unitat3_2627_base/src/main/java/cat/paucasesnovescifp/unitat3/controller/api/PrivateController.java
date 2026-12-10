package cat.paucasesnovescifp.unitat3.controller.api;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/private")
public class PrivateController {

    @GetMapping("/me")
    public CurrentUser me(Authentication authentication){
        return new CurrentUser(
                authentication.getName(),
                authentication.getAuthorities().stream()
                        .map(authority -> authority.getAuthority())
                        .sorted()
                        .toList()
        );
    }


    public record CurrentUser(String username, List<String> authorities){}
}
