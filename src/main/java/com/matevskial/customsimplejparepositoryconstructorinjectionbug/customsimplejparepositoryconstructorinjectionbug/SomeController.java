package com.matevskial.customsimplejparepositoryconstructorinjectionbug.customsimplejparepositoryconstructorinjectionbug;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class SomeController {

    private final SomeRepository someRepository;

    public SomeController(SomeRepository someRepository) {
        this.someRepository = someRepository;
    }

    @GetMapping
    public SomeEntity test() {
        return someRepository.findById("abc").orElse(null);
    }
}
