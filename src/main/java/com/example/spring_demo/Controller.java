package com.example.spring_demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    // Spring automatically picks this up from the Env Variable
    // that Kubernetes injected!
    @Value("${FEATURE_NEW_CHECKOUT:false}")
    private boolean isFeatureEnabled;

    @GetMapping("/check")
    public String checkFeature() {
        return "Is the new checkout enabled? " + isFeatureEnabled;
    }
}
