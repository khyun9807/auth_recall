package ss7.sessionbasic;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PostController {

    @GetMapping("/post/{postId}")
    public String post(@PathVariable("postId") Long postId) {
        System.out.println("PostController.post");

        if(authCheck(postId))
            return "redirect:/";
        return "redirect:/join";
    }

    public boolean authCheck(Long postId) {
        String username =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        System.out.println("username = " + username);
        return username.equals("aa") && postId.equals(1L);
    }
}
