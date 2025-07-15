package org.web.auto.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SwaggerRedirectConfig {

    // redirect the conventional swagger-ui endpoint to the webjar
    @GetMapping({"/swagger-ui/index.html", "/swagger-ui.html"})
    public String redirectToSwaggerUI() {
        // note: version hardcoded matching the webjar on the classpath
        return "redirect:/webjars/swagger-ui/4.18.1/index.html?url=/v3/api-docs";
    }
}
